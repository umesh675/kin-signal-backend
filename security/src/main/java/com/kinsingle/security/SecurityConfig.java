package com.kinsingle.security;

import com.kinsingle.model.JwtSupport;
import jakarta.servlet.DispatcherType;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Configuration
@EnableAsync
public class SecurityConfig {

    private final SecretKey otpKey;
    private final SecretKey accessKey;

    public SecurityConfig(
            @Value("${jwt.otp.secret}") String otpSecret,
            @Value("${jwt.access.secret}") String accessSecret) {
        this.otpKey = toSecretKey(otpSecret);
        this.accessKey = toSecretKey(accessSecret);
    }

    @Bean
    public JwtEncoder otpJwtEncoder() {
        return JwtSupport.encoder(otpKey);
    }

    @Bean
    public JwtDecoder otpJwtDecoder() {
        return JwtSupport.decoder(otpKey);
    }

    @Bean
    public JwtEncoder accessJwtEncoder() {
        return JwtSupport.encoder(accessKey);
    }

    @Bean
    public JwtDecoder accessJwtDecoder() {
        return JwtSupport.decoder(accessKey);
    }

    @Bean
    @ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth-> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        .requestMatchers(HttpMethod.POST,
                                "v1/users/registration",
                                "v1/auth/otp/request",
                                "v1/auth/otp/verify").permitAll()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(oauth->
                        oauth.jwt(jwt -> jwt.decoder(accessJwtDecoder())))
                .build();
    }
    public static SecretKey toSecretKey(String secret) {
        byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
        if (bytes.length < 32) {
            throw new IllegalArgumentException(
                    "Each JWT secret must be at least 32 UTF-8 bytes for HS256");
        }
        return new SecretKeySpec(bytes, "HmacSHA256");
    }
}
