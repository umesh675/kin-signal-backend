package com.kinsingle.repo;

import com.kinsingle.entity.RelativeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RelativeDetailRepo extends JpaRepository<RelativeDetails,Integer> {

    public List<RelativeDetails> findAllByUserId(int userId);
}
