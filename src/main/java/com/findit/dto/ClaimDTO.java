package com.findit.dto;

import java.time.LocalDateTime;

import com.findit.entity.Item;
import com.findit.entity.User;

public class ClaimDTO {
	
	private Long claimId;
	private ItemDTO item;
	private UserDTO claimer;
	private String status;
	private LocalDateTime claimedAt;
	
	
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public ItemDTO getItem() {
		return item;
	}
	public void setItem(ItemDTO item) {
		this.item = item;
	}
	public UserDTO getClaimer() {
		return claimer;
	}
	public void setClaimer(UserDTO claimer) {
		this.claimer = claimer;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getClaimedAt() {
		return claimedAt;
	}
	public void setClaimedAt(LocalDateTime claimedAt) {
		this.claimedAt = claimedAt;
	}
	
	

}


