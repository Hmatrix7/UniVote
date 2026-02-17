package com.univote.service;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ElectionService {
    private volatile boolean active = false;
    private volatile LocalDateTime startedAt;

    public boolean isActive() { return active; }
    public void start() { active = true; startedAt = LocalDateTime.now(); }
    public void end() { active = false; }
    public LocalDateTime getStartedAt() { return startedAt; }
}
