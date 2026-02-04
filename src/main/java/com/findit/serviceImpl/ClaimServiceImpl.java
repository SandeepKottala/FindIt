package com.findit.serviceImpl;

import org.springframework.stereotype.Service;

import com.findit.dto.ClaimDTO;
import com.findit.entity.Claim;
import com.findit.entity.Item;
import com.findit.entity.User;
import com.findit.mapper.ClaimMapper;
import com.findit.pojo.CreateClaimRequest;
import com.findit.repository.ClaimRepository;
import com.findit.repository.ItemRepository;
import com.findit.repository.UserRepository;
import com.findit.service.ClaimService;

@Service
public class ClaimServiceImpl implements ClaimService {
	
	private ClaimRepository claimRepository;
	private UserRepository userRepository;
	private ItemRepository itemRepository;
	
	public ClaimServiceImpl(ClaimRepository claimRepository, UserRepository userRepository,
			ItemRepository itemRepository) {
		super();
		this.claimRepository = claimRepository;
		this.userRepository = userRepository;
		this.itemRepository = itemRepository;
	}

	public ClaimDTO createClaim(CreateClaimRequest createClaimRequest) {
		User user = userRepository.findById(createClaimRequest.getClaimer())
				.orElseThrow(() -> new RuntimeException("User not found"));
		Item item = itemRepository.findById(createClaimRequest.getItem())
				.orElseThrow(() -> new RuntimeException("Item not found"));
		
		Claim claim = ClaimMapper.toClaimEntity(createClaimRequest, item, user);
		
		Claim savedClaim = claimRepository.save(claim);
		
		return ClaimMapper.toClaimDTO(savedClaim);
	}

}
