package com.kinsingle.serviceImpl;

import com.kinsingle.entity.RelativeDetails;
import com.kinsingle.model.NotFoundException;
import com.kinsingle.model.RelativeDetailModel;
import com.kinsingle.repo.RelativeDetailRepo;
import com.kinsingle.repo.UserDetailsRepo;
import com.kinsingle.service.RelativeDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RelativeDetailsServiceImpl implements RelativeDetailsService {

    @Autowired
    private UserDetailsRepo userRepo;
    @Autowired
    private RelativeDetailRepo relativeDetailRepo;

    @Override
    public void addRelative(int userId, RelativeDetailModel relativeDetails) {

        if(!userRepo.existsById(userId)){
            throw new NotFoundException("user with this userid not found");
        }
        RelativeDetails details = RelativeDetails.builder()
                .firstName(relativeDetails.getFirstName())
                .lastName(relativeDetails.getLastName())
                .mobNo(relativeDetails.getMobNo())
                .emailId(relativeDetails.getEmailId())
                .relationName(relativeDetails.getRelationName())
                .userId(userId).build();

        relativeDetailRepo.save(details);
    }

    @Override
    public List<RelativeDetailModel> getRelatives(int userId) {

        if(!userRepo.existsById(userId)){
            throw new NotFoundException("user with this userid not found");
        }

        return relativeDetailRepo.findAllByUserId(userId).stream()
                .map(details -> new RelativeDetailModel(
                        details.getFirstName(),
                        details.getLastName(),
                        details.getMobNo(),
                        details.getEmailId(),
                        details.getRelationName()
                ))
                .toList();
    }
}
