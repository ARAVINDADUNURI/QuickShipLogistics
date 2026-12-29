package com.auth.service;

import com.auth.dto.AuthResponseDTO;
import com.auth.dto.LoginRequestDTO;
import com.auth.dto.RegistrationRequestDTO;

public interface AuthenticationService {
	
	public AuthResponseDTO signUp(RegistrationRequestDTO registrationRequestDTO);
	
	public AuthResponseDTO login(LoginRequestDTO loginRequestDTO);

}
