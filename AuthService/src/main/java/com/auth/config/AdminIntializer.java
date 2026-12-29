package com.auth.config;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.auth.dao.UserRepository;
import com.auth.model.User;
import com.auth.util.Role;

@Configuration
public class AdminIntializer {
	
	@Value("${admin.email}")
	private String adminEmail;
	
	@Value("${admin.password}")
	private String adminPassword;
	
	@Bean
	CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			
			if(userRepository.findByEmail(adminEmail).isEmpty()) {
				User admin = new User();
				
				admin.setFullName("QuickShipAdmin");
				admin.setEmail(adminEmail);
				admin.setPhoneNo("6309791871");
				admin.setPassword(passwordEncoder.encode(adminPassword));
				admin.setRole(Role.ADMIN);
				admin.setCreatedAt(LocalDateTime.now());
				admin.setUpdatedAt(LocalDateTime.now());
				admin.setActive(true);
				userRepository.save(admin);
			}
		};
	}

}
