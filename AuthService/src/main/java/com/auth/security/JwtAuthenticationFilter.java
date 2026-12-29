package com.auth.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.micrometer.common.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	
	private final JwtService jwtService;	
	public JwtAuthenticationFilter(JwtService jwtService) {
		this.jwtService = jwtService;
	}
	
	@Autowired
	private CustomerUserDetailsService userDetailsService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		final String authHeader = request.getHeader("Authorization");
		final String token;
		final String userName;
		
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;		
		}

		token = authHeader.substring(7);
		
		try {
		userName = jwtService.extractUserName(token);
		if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {	
			UserDetails userDetails = userDetailsService.loadUserByUsername(userName);
			
			boolean valid = jwtService.isTokenValid(token, userDetails.getUsername());
		if (valid) {    		
			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken
																(userDetails,null, userDetails.getAuthorities());
			
			SecurityContextHolder.getContext().setAuthentication(authToken);
			}
		}
		}
		catch(Exception e) {
		    SecurityContextHolder.clearContext();
		    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		    response.getWriter().write("Invalid or expired JWT token");
		    return;
		
		}
		filterChain.doFilter(request, response);
	}

}