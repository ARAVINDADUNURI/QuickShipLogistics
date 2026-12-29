package com.quickship.commonsecurity.filter;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.quickship.commonsecurity.model.UserPrincipal;
import com.quickship.commonsecurity.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
	
	@Autowired
	JwtService jwtService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)throws ServletException, IOException {
		
		final String authHeader = request.getHeader("Authorization");
		final String token;
				
		if(authHeader == null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		try {
		token = authHeader.substring(7);
		final String userName = jwtService.extractUserName(token);
		Long userId = jwtService.extractClaim(token, claims -> claims.get("userId", Number.class).longValue());
		String role = jwtService.extractClaim(token, claims -> claims.get("role", String.class));
		
		if (userId == null || role == null || !jwtService.isTokenValid(token, userName)) {
			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.getWriter().write("Invalid or expired JwtToken");
			return;
		}
		
			UserPrincipal userPrincipal = new UserPrincipal(userId, userName, role);
//			?Converts into Spring security format 
		    List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));
		    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userPrincipal, null, authorities);

		    SecurityContextHolder.getContext().setAuthentication(authToken);
		} catch(Exception e) {
			SecurityContextHolder.clearContext();
			 response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
	            response.getWriter().write("Invalid or expired JWT token");
	            return;
	        
		}
		filterChain.doFilter(request, response);
	}

	
}
