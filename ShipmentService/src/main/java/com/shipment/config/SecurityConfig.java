package com.shipment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.quickship.commonsecurity.filter.JwtAuthenticationFilter;
import com.shipment.filter.InternalApiKeyFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
	
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	
	@Autowired
	private InternalApiKeyFilter internalApiKeyFilter;
	
	 @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

	        httpSecurity
	            .csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers(
	                    "/swagger-ui/**",
	                    "/v3/api-docs/**",
	                    "/swagger-ui.html",
	                    "/actuator/health",
	                    "/shipment/internal/**"
	                ).permitAll()
	                .anyRequest().authenticated()
	            )
	            .sessionManagement(session ->
	                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	            )
	            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
	            .addFilterBefore(internalApiKeyFilter, JwtAuthenticationFilter.class);

	        return httpSecurity.build();
	    }
	 
	 @Bean
	 public FilterRegistrationBean<InternalApiKeyFilter> internalApiKeyFilterRegistration(
	         InternalApiKeyFilter filter) {

	     FilterRegistrationBean<InternalApiKeyFilter> registration = new FilterRegistrationBean<>(filter);
	     registration.setEnabled(false);
	     return registration;
	 }
	}