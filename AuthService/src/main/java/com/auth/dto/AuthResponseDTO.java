package com.auth.dto;

import com.auth.util.Role;

import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponseDTO {
	
	private String accessToken;
	
	private String tokenType;
	
	private Long expiresIn;
	
	private Long userId;
	
	private String fullName;
	
	@Email
	private String email;
	
	private Role role;

}
