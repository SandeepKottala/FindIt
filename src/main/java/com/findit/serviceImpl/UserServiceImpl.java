package com.findit.serviceImpl;

import org.springframework.stereotype.Service;

import com.findit.dto.UserDTO;
import com.findit.entity.User;
import com.findit.mapper.UserMapper;
import com.findit.repository.UserRepository;
import com.findit.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	private UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}
	
	
	public UserDTO createUser(UserDTO userDTO) {
		
		User user = UserMapper.toUserEntity(userDTO);
		User savedUser = userRepository.save(user);
		return UserMapper.toUserDTO(savedUser);
	}
	
	public UserDTO getUserByID(Long userId) {
		
		User user = userRepository.getById(userId);
		return UserMapper.toUserDTO(user);
		
	}

}
