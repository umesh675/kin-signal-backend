package com.kinsingle.service;

import com.kinsingle.entity.UserDetails;

public interface UserDetailsService {

    public void registration(UserDetails userDetails);
    public void updateProfile(UserDetails userDetails);
    public UserDetails findByEmailId(String emailId);
    public boolean existUserDetailByEmailId(String emailId);
}
