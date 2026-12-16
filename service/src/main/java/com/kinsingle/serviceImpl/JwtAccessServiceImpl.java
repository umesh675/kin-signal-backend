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

    private final Duration ACCESS_TTL;

    private final JwtEncoder encoder;

    public JwtAccessServiceImpl(@Qualifier("accessJwtEncoder") JwtEncoder encoder,
                                @Value("${access.ttl}") int ttl) {
        this.encoder = encoder;
        this.ACCESS_TTL = Duration.ofMinutes(ttl);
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
