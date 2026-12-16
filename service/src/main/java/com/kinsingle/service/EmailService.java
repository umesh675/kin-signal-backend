package com.kinsingle.service;

import org.springframework.scheduling.annotation.Async;

public interface EmailService {

    public void sendOtpEmail(String toEmail, String otp);
}
