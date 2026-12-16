package com.kinsingle.serviceImpl;

import com.kinsingle.model.JwtSupport;
import com.kinsingle.service.JwtAccessService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class JwtAccessServiceImpl implements JwtAccessService {

    @Value("${access.ttl}")
    private int ttl;

    private final Duration ACCESS_TTL = Duration.ofMinutes(ttl);

    private final JwtEncoder encoder;

    public JwtAccessServiceImpl(@Qualifier("accessJwtEncoder") JwtEncoder encoder) {
        this.encoder = encoder;
    }

    @Override
    public String issueAccessToken(String emailId) {
        var claims = JwtSupport.claims(ACCESS_TTL)
                .subject(emailId)
                .build();

        return JwtSupport.encode(encoder, claims);
    }

    @Override
    public Duration getAccessTtl() {
        return ACCESS_TTL;
    }
}
