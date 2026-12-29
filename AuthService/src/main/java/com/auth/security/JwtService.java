package com.auth.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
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
	
	@Value("${jwt.expiration}")
	private long jwtExpiration;
	
	public String extractUserName(String token) {

		return extractClaim(token, Claims :: getSubject);
	}
	
	public<T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		
		final Claims claims = extractAllClaims(token);
		return claimsResolver.apply(claims);
	}
	
	public String generateToken(String userName) {
		return generateToken(new HashMap<>(), userName);
	}
	public String generateToken(Map<String, Object> extraClaims, String userName) {
		return buildToken(extraClaims, userName, jwtExpiration);
	}

	private String buildToken(Map<String, Object> extraClaims, String userName, long expiration) {
		
		 return Jwts.builder()
				 .claims(extraClaims)
				 .subject(userName)
				 .issuedAt(new Date(System.currentTimeMillis()))
				 .expiration(new Date(System.currentTimeMillis() + expiration))
				 .signWith(getSignInKey())
				 .compact();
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
