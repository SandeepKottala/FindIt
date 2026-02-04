package com.findit.pojo;

import java.time.LocalDateTime;

import com.findit.dto.ItemDTO;
import com.findit.dto.UserDTO;

public class CreateClaimRequest {
	
	private Long claimId;
	private Long item;
	private Long claimer;
	private String status;
	private LocalDateTime claimedAt;
	
	
	public Long getClaimId() {
		return claimId;
	}
	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}
	public Long getItem() {
		return item;
	}
	public void setItem(Long item) {
		this.item = item;
	}
	public Long getClaimer() {
		return claimer;
	}
	public void setClaimer(Long claimer) {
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
