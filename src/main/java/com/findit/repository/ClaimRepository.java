package com.findit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.findit.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, Long>{

}
