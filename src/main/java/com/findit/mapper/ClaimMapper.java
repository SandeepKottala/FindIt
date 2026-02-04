package com.findit.mapper;

import com.findit.dto.ClaimDTO;
import com.findit.dto.ItemDTO;
import com.findit.dto.UserDTO;
import com.findit.entity.Claim;
import com.findit.entity.Item;
import com.findit.entity.User;
import com.findit.pojo.CreateClaimRequest;

public class ClaimMapper {
	
	public static Claim toClaimEntity(CreateClaimRequest createClaimRequest,
			Item item, User claimer) {
		
		Claim claim = new Claim();
		
		claim.setItem(item);
		claim.setClaimer(claimer);
		claim.setStatus(createClaimRequest.getStatus());
		claim.setClaimedAt(createClaimRequest.getClaimedAt());
		
		return claim;	
	}
	
	public static ClaimDTO toClaimDTO(Claim claim) {
		
		
		UserDTO userDTO = new UserDTO();
		userDTO.setUserId(claim.getClaimer().getUserId());
		userDTO.setName(claim.getClaimer().getName());
		userDTO.setEmail(claim.getClaimer().getEmail());
		userDTO.setRole(claim.getClaimer().getRole());
		
		ItemDTO itemDTO = new ItemDTO();
		itemDTO.setItemId(claim.getItem().getItemId());
		itemDTO.setItemName(claim.getItem().getItemName());
		itemDTO.setDescription(claim.getItem().getDescription());
		itemDTO.setLocation(claim.getItem().getLocation());
		itemDTO.setReportedAt(claim.getItem().getReportedAt());
		itemDTO.setReportedBy(userDTO);
		itemDTO.setStatus(claim.getItem().getStatus());
		
		ClaimDTO claimDTO = new ClaimDTO();
		claimDTO.setClaimId(claim.getClaimId());
		claimDTO.setStatus(claim.getStatus());
		claimDTO.setClaimedAt(claim.getClaimedAt());
		claimDTO.setClaimer(userDTO);
		claimDTO.setItem(itemDTO);
		
		return claimDTO;
		
		
	}

}
