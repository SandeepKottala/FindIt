package com.findit.mapper;

import com.findit.dto.ClaimDTO;
import com.findit.entity.Claim;
import com.findit.entity.Item;
import com.findit.entity.User;

public class ClaimMapper {
	
	public static Claim toClaimEntity(ClaimDTO claimDTO,
			Item item, User claimer) {
		
		Claim claim = new Claim();
		
		claim.setItem(item);
		claim.setClaimer(claimer);
		claim.setStatus(claimDTO.getStatus());
		claim.setClaimedAt(claimDTO.getClaimedAt());
		
		return claim;	
	}
	
	public static ClaimDTO toClaimDTO(Claim claim, 
			Item item, User claimer) {
		
		ClaimDTO claimDTO = new ClaimDTO();
		
		claimDTO.setClaimId(claim.getClaimId());
		claimDTO.setItem(item);
		claimDTO.setClaimer(claimer);
		claimDTO.setStatus(claim.getStatus());
		claimDTO.setClaimedAt(claim.getClaimedAt());
		
		return claimDTO;
		
		
	}

}
