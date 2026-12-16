package com.kinsingle.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record VerifyOtpRequest(
        @NotBlank @Email @Pattern(regexp = "^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$")
        @Size(max = 254) String emailId,
        @NotBlank @Pattern(regexp = "[A-Za-z0-9]{8}") String otp,
        @NotBlank @Size(max = 2048) String token
) {
}
