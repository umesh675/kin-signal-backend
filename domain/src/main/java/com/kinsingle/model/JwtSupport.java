package com.kinsingle.model;

import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;

import javax.crypto.Mac;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.time.Instant;

public final class JwtSupport {

    public static JwtClaimsSet.Builder claims(Duration ttl) {
        Instant now = Instant.now();
        return JwtClaimsSet.builder()
                .issuedAt(now)
                .expiresAt(now.plus(ttl));
    }

    public static JwtEncoder encoder(SecretKey signingKey) {
        return NimbusJwtEncoder.withSecretKey(signingKey)
                .algorithm(MacAlgorithm.HS256)
                .build();
    }

    public static JwtDecoder decoder(SecretKey signingKey) {
        var decoder = NimbusJwtDecoder.withSecretKey(signingKey)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();

        decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(
                new JwtTimestampValidator(Duration.ZERO),
                new JwtClaimValidator<Instant>(JwtClaimNames.EXP, obj -> true)));

        return decoder;
    }

    public static String encode(JwtEncoder encoder, JwtClaimsSet claims) {
        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        return encoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
    }

    public static byte[] hmac(SecretKey key, String value) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(key);
            return mac.doFinal(value.getBytes(StandardCharsets.UTF_8));
        } catch (GeneralSecurityException ex) {
            throw new IllegalStateException("Unable to compute HMAC", ex);
        }
    }
}
