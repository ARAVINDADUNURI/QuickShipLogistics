package com.shipment.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class InternalApiKeyFilter extends OncePerRequestFilter {

	@Value("${internal.api-key}")
	private String expectedApiKey;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
				
		String apiKey = request.getHeader("X-Internal-API-Key");
//		System.out.println("API key received: " + (apiKey != null));
//		System.out.println("API keys match: " + expectedApiKey.equals(apiKey));
		if(apiKey == null || !expectedApiKey.equals(apiKey)) {
			response.sendError(HttpServletResponse.SC_FORBIDDEN, "Invalid Internal API Key");
			return;
		}
		filterChain.doFilter(request, response);
		
	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
	    return !request.getRequestURI().startsWith("/shipment/internal/");
	}

}
