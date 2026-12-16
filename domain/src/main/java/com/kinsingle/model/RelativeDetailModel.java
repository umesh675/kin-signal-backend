package com.kinsingle.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RelativeDetailModel {

    @NotNull(message = "First name is required")
    private String firstName;

    @NotNull(message = "Last name is required")
    private String lastName;

    @Pattern(
            regexp = "^[1-9][0-9]{9}$",
            message = "Mobile number must be 10 digits and cannot start with 0"
    )
    private String mobNo;

    @Email(message = "Invalid email format")
    @Pattern(
            regexp = "^[A-Za-z0-9]+([._%+-][A-Za-z0-9]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$",
            message = "Invalid email address"
    )
    private String emailId;

    @NotNull(message = "Relation Name is Required")
    private String relationName;

}
