package com.polling.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.polling.demo.entity.Poll;
import com.polling.demo.entity.Vote;
import com.polling.demo.repository.PollRepository;
import com.polling.demo.repository.VoteRepository;
import com.polling.demo.service.VoteService;

@RestController
@RequestMapping("/vote")
@CrossOrigin("*")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private PollRepository pollRepository;

    @PostMapping
    public String submitVote(@RequestBody Map<String, Object> request) {
        try {
            Long pollId = Long.valueOf(request.get("pollId").toString());
            String studentName = request.get("studentName").toString();
            String answer = request.get("answer").toString();

            voteService.submitVote(pollId, studentName, answer);

            return "Vote submitted successfully";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    @GetMapping("/results/{pollId}")
    public Map<String, Object> getResults(@PathVariable Long pollId) {
        return voteService.getResults(pollId);
    }

    @GetMapping("/count")
    public long getVoteCount() {
        return voteRepository.count();
    }

    @GetMapping("/student/{studentName}")
    public List<Vote> getStudentVotes(@PathVariable String studentName) {
        return voteRepository.findByStudentName(studentName);
    }

    @GetMapping("/poll/{pollId}")
    public List<Vote> getVotesByPoll(@PathVariable Long pollId) {
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found"));

        return voteRepository.findByPoll(poll);
    }
}