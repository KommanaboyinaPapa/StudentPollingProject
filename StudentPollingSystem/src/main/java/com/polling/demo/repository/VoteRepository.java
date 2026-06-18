package com.polling.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.polling.demo.entity.Poll;
import com.polling.demo.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long> {

    List<Vote> findByPoll(Poll poll);

    boolean existsByPollAndStudentName(Poll poll, String studentName);

    List<Vote> findByStudentName(String studentName);
}