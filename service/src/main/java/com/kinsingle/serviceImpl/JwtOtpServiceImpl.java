package com.kinsingle.serviceImpl;

import com.kinsingle.model.JwtSupport;
import com.kinsingle.security.SecurityConfig;
import com.kinsingle.service.JwtOtpService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.stereotype.Service;


import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.HexFormat;
import java.util.UUID;
import java.security.MessageDigest;

@Service
public class JwtOtpServiceImpl implements JwtOtpService {

    @Value("${otp.characters}")
    private String otpChars;

    @Value("${otp.size}")
    private int otpSize;

    private final Duration OTP_TTL;

    private final SecureRandom random = new SecureRandom();
    private final JwtEncoder encoder;
    private final JwtDecoder decoder;
    private final SecretKey otpKey;

    public JwtOtpServiceImpl(
            @Qualifier("otpJwtEncoder") JwtEncoder encoder,
            @Qualifier("otpJwtDecoder") JwtDecoder decoder,
            @Value("${jwt.otp.secret}") String otpSecret,
            @Value("${otp.ttl}") int ttl) {
        this.encoder = encoder;
        this.decoder = decoder;
        this.otpKey = SecurityConfig.toSecretKey(otpSecret);
        this.OTP_TTL = Duration.ofMinutes(ttl);
    }

    @Override
    public String generateOtp() {
        StringBuilder otp = new StringBuilder(otpSize);

        for(int i = 0;i<otpSize;i++){
            otp.append(otpChars.charAt(random.nextInt(otpChars.length())));
        }

        return otp.toString();
    }

    @Override
    public String createOtpToken(String emailId, String otp) {
        String nonce = UUID.randomUUID().toString();

        var claims = JwtSupport.claims(OTP_TTL)
                .id(nonce)
                .claim("otp_proof", otpProof(nonce, emailId, otp))
                .build();

        return JwtSupport.encode(encoder, claims);
    }

    @Override
    public boolean verifyOtpToken(String otpToken, String emailId, String otp) {
        try {
            Jwt challenge = decoder.decode(otpToken);
            String nonce = challenge.getId();
            String embeddedProof = challenge.getClaimAsString("otp_proof");

            if (nonce == null || embeddedProof == null) {
                return false;
            }

            String expectedProof = otpProof(nonce, emailId, otp);
            return MessageDigest.isEqual(
                    expectedProof.getBytes(StandardCharsets.US_ASCII),
                    embeddedProof.getBytes(StandardCharsets.US_ASCII));
        } catch (JwtException ex) {
            return false;
        }
    }

    @Override
    public Duration getOtpTtl() {
        return OTP_TTL;
    }

    private String otpProof(String nonce, String emailId, String otp) {
        String input = "otp-proof-v1\n" + nonce + "\n" + emailId + "\n" + otp;
        return HexFormat.of().formatHex(JwtSupport.hmac(otpKey, input));
    }
}
