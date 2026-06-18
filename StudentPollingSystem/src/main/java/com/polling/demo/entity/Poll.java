package com.polling.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;

    private Boolean active = true;

    private LocalDateTime expiryTime;

    public Poll() {
    }

    public Poll(Long id, String question, Boolean active, LocalDateTime expiryTime) {
        this.id = id;
        this.question = question;
        this.active = active;
        this.expiryTime = expiryTime;
    }

    public Long getId() {
        return id;
    }

    public String getQuestion() {
        return question;
    }

    public Boolean getActive() {
        return active;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setExpiryTime(LocalDateTime expiryTime) {
        this.expiryTime = expiryTime;
    }
}