package com.polling.demo.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.polling.demo.entity.Poll;
import com.polling.demo.entity.Vote;
import com.polling.demo.repository.PollRepository;
import com.polling.demo.repository.VoteRepository;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private PollRepository pollRepository;

    public Vote submitVote(Long pollId, String studentName, String answer) {

        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found"));

        if (poll.getExpiryTime() != null &&
                poll.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voting closed. Poll expired.");
        }

        boolean alreadyVoted =
                voteRepository.existsByPollAndStudentName(poll, studentName);

        if (alreadyVoted) {
            throw new RuntimeException("You have already voted for this poll");
        }

        Vote vote = new Vote();
        vote.setPoll(poll);
        vote.setStudentName(studentName);
        vote.setAnswer(answer.toUpperCase());

        return voteRepository.save(vote);
    }

    public Map<String, Object> getResults(Long pollId) {

        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found with id: " + pollId));

        List<Vote> votes = voteRepository.findByPoll(poll);

        long yesVotes = votes.stream()
                .filter(v -> v.getAnswer().equals("YES"))
                .count();

        long noVotes = votes.stream()
                .filter(v -> v.getAnswer().equals("NO"))
                .count();

        long totalVotes = votes.size();

        double yesPercentage = totalVotes == 0 ? 0 :
                Math.round((yesVotes * 100.0 / totalVotes) * 100.0) / 100.0;

        double noPercentage = totalVotes == 0 ? 0 :
                Math.round((noVotes * 100.0 / totalVotes) * 100.0) / 100.0;

        Map<String, Object> result = new HashMap<>();
        result.put("yesVotes", yesVotes);
        result.put("noVotes", noVotes);
        result.put("totalVotes", totalVotes);
        result.put("yesPercentage", yesPercentage);
        result.put("noPercentage", noPercentage);

        return result;
    }
}