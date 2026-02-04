package com.findit.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "claims")
public class Claim {
	
	@Id
	@GeneratedValue
	private Long claimId;
	
	@ManyToOne
	@JoinColumn(name = "item_id")
	private Item item;
	
	@ManyToOne
	@JoinColumn(name = "claimer_id")
	private User claimer;
	private String status;
	private LocalDateTime claimedAt;
	
	
	public Claim() {
		this.status = "PENDING";
		this.claimedAt = LocalDateTime.now();
	}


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
