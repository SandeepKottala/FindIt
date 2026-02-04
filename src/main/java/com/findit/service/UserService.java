package com.findit.service;

import com.findit.dto.UserDTO;

public interface UserService {
	
	UserDTO createUser(UserDTO userDTO);
	UserDTO getUserByID(Long userId);

}
