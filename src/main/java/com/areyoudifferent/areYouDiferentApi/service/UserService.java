package com.areyoudifferent.areYouDiferentApi.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.areyoudifferent.areYouDiferentApi.dto.UserDto;
import com.areyoudifferent.areYouDiferentApi.entity.User;
import com.areyoudifferent.areYouDiferentApi.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	@Autowired
	BCryptPasswordEncoder passwordEncoder;
	
	// cria usuario - POST
	public ResponseEntity<Void> createUser(UserDto userReceived) {
		
		if(userReceived.username().isBlank()) {
			return ResponseEntity.badRequest().build();
		}
		
		if(userReceived.password().length() < 8) {
			return ResponseEntity.badRequest().build();
		}
		
		var cyptografedPass = passwordEncoder.encode(userReceived.password());
		
		User user = new User(userReceived.username(), cyptografedPass); 
		
		userRepository.save(user);
		
		return ResponseEntity.ok().build();
	}
}
