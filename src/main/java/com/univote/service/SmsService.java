package com.univote.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SmsService {
    private final Logger log = LoggerFactory.getLogger(SmsService.class);

    // Mock SMS sender - replace with Africa's Talking integration in production
    public void sendOtp(String phoneNumber, String message) {
        log.info("[MOCK SMS] To={} Msg={}", phoneNumber, message);
    }
}
