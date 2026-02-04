package com.findit.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.findit.dto.ClaimDTO;
import com.findit.pojo.CreateClaimRequest;
import com.findit.service.ClaimService;

@RestController
@RequestMapping("/api/claim")
public class ClaimController {
	
	private ClaimService claimService;
	
	public ClaimController(ClaimService claimService) {
		super();
		this.claimService = claimService;
	}

	@PostMapping
	public ResponseEntity<ClaimDTO> createClaim(@RequestBody CreateClaimRequest createClaimRequest) {
		
		ClaimDTO claim = claimService.createClaim(createClaimRequest);
		
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(claim);
		
	}
	

}
