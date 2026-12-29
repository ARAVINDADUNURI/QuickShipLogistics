package com.quickship.commonsecurity.service;

import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtService {
	
	@Value("${jwt.secret}")
	private String secretKeyBase64;
	
	public String extractUserName(String token) {
		return extractClaim(token, Claims :: getSubject);
	}
	public<T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}
	public boolean isTokenValid(String token, String userName) {
		try {
			final String userNameFromToken = extractUserName(token);
			
			return userNameFromToken.equals(userName)&& !isTokenExpired(token);
		}catch (JwtException | IllegalArgumentException e) {
			return false;
		}
	}
	private boolean isTokenExpired(String token) {
		return extractExpiration(token).before(new Date());
	}
	
	private Date extractExpiration(String token) {
		return extractClaim(token, Claims :: getExpiration);
	}
	
	private Claims extractAllClaims(String token) {
		  return Jwts.parser()
		            .verifyWith(getSignInKey())
		            .build()
		            .parseSignedClaims(token)
		            .getPayload();
	}
	private SecretKey getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secretKeyBase64);
		return Keys.hmacShaKeyFor(keyBytes);
	}
}
