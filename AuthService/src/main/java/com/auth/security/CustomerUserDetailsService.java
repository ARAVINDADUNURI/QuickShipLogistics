package com.auth.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.auth.dao.UserRepository;
import com.auth.model.User;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
	
	private final UserRepository userRepository;;
	
	public CustomerUserDetailsService(UserRepository userRepository) {
		this.userRepository = userRepository;
		
	}
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user = userRepository.findByEmail(username)
				.orElseThrow(() -> new UsernameNotFoundException("Customer not found with email : " + username));
		
		return new CustomerUserDetails(user);
	}



}
