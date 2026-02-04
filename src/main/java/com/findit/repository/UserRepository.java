package com.findit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.findit.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
