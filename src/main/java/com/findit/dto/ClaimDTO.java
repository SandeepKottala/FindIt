package com.findit.dto;

import java.time.LocalDateTime;

import com.findit.entity.Item;
import com.findit.entity.User;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class ClaimDTO {
	
	private Long claimId;
	private Item item;
	private User claimer;
	private String status;
	private LocalDateTime claimedAt;
	
	
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public Item getItem() {
		return item;
	}
	public void setItem(Item item) {
		this.item = item;
	}
	public User getClaimer() {
		return claimer;
	}
	public void setClaimer(User claimer) {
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


