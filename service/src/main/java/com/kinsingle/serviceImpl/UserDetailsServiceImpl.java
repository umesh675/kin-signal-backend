package com.kinsingle.serviceImpl;

import com.kinsingle.entity.UserDetails;
import com.kinsingle.model.NotFoundException;
import com.kinsingle.repo.UserDetailsRepo;
import com.kinsingle.service.UserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserDetailsRepo userDetailsRepo;

    @Override
    public void registration(UserDetails userDetails) {
        userDetailsRepo.save(userDetails);
    }

    @Override
    public void updateProfile(UserDetails userDetails) {
        userDetailsRepo.findById(userDetails.getId())
                .ifPresentOrElse(details -> {
                    details.setFirstName(userDetails.getFirstName());
                    details.setLastName(userDetails.getLastName());
                    details.setMobNo(userDetails.getMobNo());
                    details.setEmailId(userDetails.getEmailId());
                    userDetailsRepo.save(details);
                },()->{
                    throw new NotFoundException("user not found with this details");
                });
    }

    @Override
    public UserDetails findByEmailId(String emailId) {
        return userDetailsRepo.findByEmailId(emailId);
    }

    @Override
    public boolean existUserDetailByEmailId(String emailId) {
        return userDetailsRepo.existsUserDetailsByEmailId(emailId);
    }
}
