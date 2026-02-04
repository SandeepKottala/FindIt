package com.findit.service;

import com.findit.dto.ClaimDTO;
import com.findit.entity.Item;
import com.findit.entity.User;
import com.findit.pojo.CreateClaimRequest;
import com.findit.repository.UserRepository;

public interface ClaimService {
	
	public ClaimDTO createClaim(CreateClaimRequest createClaimRequest);
		
}
