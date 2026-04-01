package com.areyoudifferent.areYouDiferentApi.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.areyoudifferent.areYouDiferentApi.dto.UserDto;
import com.areyoudifferent.areYouDiferentApi.service.UserService;

@RestController
public class UserController {
		
	@Autowired
	UserService userService;
	
	@PostMapping("auth/signin")
	public ResponseEntity<Void> createUser(@RequestBody UserDto userReceived) {
		
		return userService.createUser(userReceived);
	}
	
}
