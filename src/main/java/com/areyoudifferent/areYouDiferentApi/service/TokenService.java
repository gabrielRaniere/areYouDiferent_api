package com.areyoudifferent.areYouDiferentApi.service;

import java.time.Instant;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.areyoudifferent.areYouDiferentApi.dto.TokenDto;
import com.areyoudifferent.areYouDiferentApi.dto.UserDto;
import com.areyoudifferent.areYouDiferentApi.entity.User;
import com.areyoudifferent.areYouDiferentApi.repository.UserRepository;

@Service
public class TokenService {
	
	@Autowired
	JwtEncoder jwtEncoder;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	BCryptPasswordEncoder passEncrypt;
	
	public ResponseEntity<TokenDto> createToken(UserDto userReceived) {
		
		Optional<User> userSearched = userRepository.findFirstByUsername(userReceived.username());
		
		if(userSearched.isEmpty() || 
				!passEncrypt.matches(userReceived.password(), userSearched.get().getPassword())) {
			
			throw new BadCredentialsException("user or password dont exist.");
		}
		
		// i've passed throught the validation, now going to create the jwt(header + payload + privateKey)
		
		Long expirationTime = 300L;
		
		Instant now = Instant.now();
		
		// it referes to the roles of the user, im gonna have only 1 role:> BASIC
		String scopes = "BASIC";
		
		JwtClaimsSet claims = JwtClaimsSet.builder()
		        .issuer("mybackend")
		        .subject(userSearched.get().getId().toString())
		        .issuedAt(now)
		        .expiresAt(now.plusSeconds(expirationTime))
		        .claim("scope", scopes)
		        .build();
		
		var jwtValue = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
		
		return ResponseEntity.ok().body(new TokenDto(jwtValue, expirationTime));
	}
}
