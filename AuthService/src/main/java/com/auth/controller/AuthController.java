package com.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.auth.dao.UserRepository;
import com.auth.dto.AuthResponseDTO;
import com.auth.dto.LoginRequestDTO;
import com.auth.dto.RegistrationRequestDTO;
import com.auth.security.JwtService;
import com.auth.service.AuthenticationService;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtService jwtService;
	
	@Autowired
	AuthenticationService authenticationService;
	
	
	@PostMapping("/signUp")
	public ResponseEntity<AuthResponseDTO> signUp( @Valid @RequestBody RegistrationRequestDTO request) {

	    AuthResponseDTO response = authenticationService.signUp(request);
	    return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	@PostMapping("/login")
	public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
		AuthResponseDTO responseDTO = authenticationService.login(loginRequestDTO);
		return ResponseEntity.ok(responseDTO);
	}
	

}
