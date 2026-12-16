package com.kinsingle.service;

import java.time.Duration;

public interface JwtOtpService {

    public String generateOtp();
    public String createOtpToken(String emailId, String otp);
    public boolean verifyOtpToken(String otpToken, String emailId, String otp);
    public Duration getOtpTtl();
}
