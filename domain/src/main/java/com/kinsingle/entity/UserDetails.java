package com.kinsingle.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Entity
@Table(name = "USERDETAILS")
@NoArgsConstructor
@Setter
@Getter
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "First name is required")
    @Column(name = "firstName", nullable = false, length = 100)
    private String firstName;

    @NotNull(message = "Last name is required")
    @Column(name = "lastName", nullable = false, length = 100)
    private String lastName;

    @Pattern(
            regexp = "^[1-9][0-9]{9}$",
            message = "Mobile number must be 10 digits and cannot start with 0"
    )
    @Column(name = "mobNo", unique = true, length = 10)
    private String mobNo;

    @Email(message = "Invalid email format")
    @Pattern(
            regexp = "^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$",
            message = "Invalid email address"
    )
    @Column(name = "emailId", unique = true, length = 255)
    private String emailId;

    @NotNull(message = "Alert time is required")
    @Column(name = "alertTime", nullable = false)
    private BigInteger alertTime;

}
