package com.auth.serviceimpl;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.auth.dao.UserRepository;
import com.auth.dto.AuthResponseDTO;
import com.auth.dto.LoginRequestDTO;
import com.auth.dto.RegistrationRequestDTO;
import com.auth.model.User;
import com.auth.security.CustomerUserDetails;
import com.auth.security.JwtService;
import com.auth.service.AuthenticationService;
import com.auth.util.Role;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtService jwtService;
	
	@Override
	public AuthResponseDTO signUp(RegistrationRequestDTO registrationRequestDTO) {
		
//		System.out.println(registrationRequestDTO);
		
		if(userRepository.findByEmail(registrationRequestDTO.getEmail()).isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered, So please try to login..");
		}
		
		User user = new User();
		BeanUtils.copyProperties(registrationRequestDTO, user);
		String password = registrationRequestDTO.getPassword();
		String encodedPassword = passwordEncoder.encode(password);
		user.setPassword(encodedPassword);
		user.setPhoneNo(registrationRequestDTO.getPhoneNo());
		user.setRole(Role.CUSTOMER);
		user.setCreatedAt(LocalDateTime.now());
		user.setUpdatedAt(LocalDateTime.now());
		user.setActive(true);
		User savedUser = userRepository.save(user);
		
		
		String token = generateUserToken(savedUser);
		return new AuthResponseDTO(
				token,"Bearer",
					    900000L,
					    savedUser.getUserId(),
					    savedUser.getFullName(),
					    savedUser.getEmail(),
					    savedUser.getRole()
					);
		
	}

	@Override
	public AuthResponseDTO login(LoginRequestDTO loginRequestDTO) {

	    Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.getEmail(),loginRequestDTO.getPassword()));
	    CustomerUserDetails customerUserDetails = (CustomerUserDetails) authentication.getPrincipal();

	    User savedUser = customerUserDetails.getCustomer();
	    String token = generateUserToken(savedUser);
	    return new AuthResponseDTO(
	        token,
	        "Bearer",
	        900000L,
	        savedUser.getUserId(),
	        savedUser.getFullName(),
	        savedUser.getEmail(),
	        savedUser.getRole()
	    );
	}
	
	private String generateUserToken(User user) {
		Map<String, Object> claims = new HashMap<>();
	    claims.put("userId", user.getUserId());
	    claims.put("role", user.getRole().name());
	    return jwtService.generateToken(claims, user.getEmail());
	}
}
