package com.findit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.findit.dto.UserDTO;
import com.findit.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
	private final UserService userService;
	
	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}


	@PostMapping()
	public String createUser(@RequestBody UserDTO userDTO) {
		
		UserDTO userCreated = userService.createUser(userDTO);
		
		return "Succesfully created user";
		
	}
	
	@GetMapping("/{userId}")
	public UserDTO getUserByID(@PathVariable Long userId) {
		
		UserDTO getUserById = userService.getUserByID(userId);
		
		return getUserById;
		
	}
	
	

}
