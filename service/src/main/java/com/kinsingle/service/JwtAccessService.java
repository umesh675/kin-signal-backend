package com.kinsingle.service;

import java.time.Duration;

public interface JwtAccessService {

    public String issueAccessToken(String emailId);
    public Duration getAccessTtl();
}
