package com.kinsingle.service;

import com.kinsingle.entity.RelativeDetails;
import com.kinsingle.model.RelativeDetailModel;

import java.util.List;

public interface RelativeDetailsService {

    public void addRelative(int userId, RelativeDetailModel relativeDetails);
    public List<RelativeDetailModel> getRelatives(int userId);
}
