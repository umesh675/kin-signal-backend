package com.kinsingle.controller;

import com.kinsingle.entity.UserDetails;
import com.kinsingle.service.UserDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/users")
public class UserDetailController {

    @Autowired
    private UserDetailsService userDetailsService;

    @PostMapping("/registration")
    public ResponseEntity<String> registration(@Valid @RequestBody UserDetails userDetails){
        userDetailsService.registration(userDetails);
        return ResponseEntity.status(HttpStatus.CREATED).body("User Registration Done");
    }

    @PatchMapping("/update/profile")
    public ResponseEntity<String> updateProfile(@Valid @RequestBody UserDetails userDetails){
        userDetailsService.updateProfile(userDetails);
        return ResponseEntity.status(HttpStatus.OK).body("User Updatetion Done");
    }
}
