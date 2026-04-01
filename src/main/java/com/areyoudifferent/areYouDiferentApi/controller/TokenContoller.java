package com.areyoudifferent.areYouDiferentApi.controller;

import javax.security.sasl.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.areyoudifferent.areYouDiferentApi.dto.TokenDto;
import com.areyoudifferent.areYouDiferentApi.dto.UserDto;
import com.areyoudifferent.areYouDiferentApi.service.TokenService;
import com.areyoudifferent.areYouDiferentApi.service.UserService;

@RestController()
public class TokenContoller {
	
	@Autowired
	TokenService tokenService;
	
	@PostMapping("auth/login")
	public ResponseEntity<TokenDto> createToken(@RequestBody UserDto userReceived) 
			throws AuthenticationException {
		return tokenService.createToken(userReceived);
	}
}
