package com.polling.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.polling.demo.entity.Poll;
import com.polling.demo.repository.PollRepository;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin("*")
public class PollController {

    @Autowired
    private PollRepository pollRepository;

    @PostMapping("/create")
    public Poll createPoll(@RequestBody Poll poll) {
        return pollRepository.save(poll);
    }

    @GetMapping
    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }
    @GetMapping("/active")
    public List<Poll> getActivePolls() {
        return pollRepository.findByActiveTrue();
    }

    @GetMapping("/{id}")
    public Poll getPollById(@PathVariable Long id) {
        return pollRepository.findById(id).orElse(null);
    }
    @DeleteMapping("/{id}")
    public String deletePoll(@PathVariable Long id) {
        pollRepository.deleteById(id);
        return "Poll deleted successfully";
    }
    @PutMapping("/deactivate/{id}")
    public String deactivatePoll(@PathVariable Long id) {
        Poll poll = pollRepository.findById(id).orElse(null);

        if (poll == null) {
            return "Poll not found";
        }

        poll.setActive(false);
        pollRepository.save(poll);

        return "Poll deactivated successfully";
    }
    @GetMapping("/count")
    public long getPollCount() {
        return pollRepository.count();
    }
  
}