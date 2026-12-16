package com.kinsingle.controller;

import com.kinsingle.model.NotFoundException;
import com.kinsingle.model.RequestEmail;
import com.kinsingle.model.TokenResponse;
import com.kinsingle.service.EmailService;
import com.kinsingle.service.JwtAccessService;
import com.kinsingle.service.JwtOtpService;
import com.kinsingle.service.UserDetailsService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.task.TaskRejectedException;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Locale;


@Slf4j
@RestController
@RequestMapping("/v1/auth/otp")
public class OtpLoginController {

    private final UserDetailsService userService;
    private final EmailService emailService;
    private final JwtOtpService jwtOtpService;
    private final JwtAccessService jwtAccessService;

    public OtpLoginController(
            UserDetailsService userService,
            EmailService emailService,
            JwtOtpService jwtOtpService,
            JwtAccessService jwtService) {
        this.userService = userService;
        this.emailService = emailService;
        this.jwtOtpService = jwtOtpService;
        this.jwtAccessService = jwtService;
    }

    @PostMapping("/request")
    public ResponseEntity<TokenResponse> requestOtp(@Valid @RequestBody RequestEmail requestEmail){
        String emailId = normalizeEmailId(requestEmail.emailId());

        if(!userService.existUserDetailByEmailId(emailId)){
            throw new NotFoundException("Their is no account with emailId\n Please SignUp");
        }
        String otp = jwtOtpService.generateOtp();
        String generateToken = jwtOtpService.createOtpToken(emailId,otp);
        try {
            emailService.sendOtpEmail(emailId, otp);
        } catch (TaskRejectedException ex) {
            log.warn("OTP email task rejected");
        }

        return ResponseEntity.accepted()
                .cacheControl(CacheControl.noStore())
                .body(new TokenResponse(generateToken, jwtOtpService.getOtpTtl().toSeconds()));
    }

    @PostMapping("/verify")
    public ResponseEntity<TokenResponse> verifyOtp(@Valid @RequestBody RequestEmail request,
                                                   @RequestHeader("OTP-CODE") String otpCode,
                                                   @RequestHeader("JWT-OTP-TOKEN") String jwtToken){

        String emailId = normalizeEmailId(request.emailId());

        if(!jwtOtpService.verifyOtpToken(jwtToken,emailId, otpCode)){
            throw invalidOtp();
        }

        String accessToken = jwtAccessService.issueAccessToken(emailId);

        return ResponseEntity.accepted().body(new TokenResponse(accessToken,
                jwtAccessService.getAccessTtl().toSeconds()));
    }

    private String normalizeEmailId(String emailId) {
        return emailId.trim().toLowerCase(Locale.ROOT);
    }

    private ResponseStatusException invalidOtp(){
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED
                        ,"Invalid Or Expired login code");
    }
}
