package com.kinsingle.repo;

import com.kinsingle.entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDetailsRepo extends JpaRepository<UserDetails,Integer> {

    public UserDetails findByEmailId(String emailId);
    public boolean existsUserDetailsByEmailId(String emailId);
}
