package com.polling.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.polling.demo.entity.Poll;

public interface PollRepository extends JpaRepository<Poll, Long> {

    List<Poll> findByActiveTrue();
}