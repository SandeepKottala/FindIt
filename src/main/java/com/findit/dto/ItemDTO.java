package com.findit.dto;

import java.time.LocalDateTime;

import com.findit.entity.User;

public class ItemDTO {
	
	private Long itemId;
	private String itemName;
	private String description;
	private String status;
	private String location;
	private LocalDateTime reportedAt;
	private UserDTO reportedBy;
	
	
	public Long getItemId() {
		return itemId;
	}
	public void setItemId(Long itemId) {
		this.itemId = itemId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public LocalDateTime getReportedAt() {
		return reportedAt;
	}
	public void setReportedAt(LocalDateTime reportedAt) {
		this.reportedAt = reportedAt;
	}
	public UserDTO getReportedBy() {
		return reportedBy;
	}
	public void setReportedBy(UserDTO reportedBy) {
		this.reportedBy = reportedBy;
	}

}
