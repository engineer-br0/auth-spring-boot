package com.mridul.auth.security;

import java.security.Key;
import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.mridul.auth.dto.AuthRequest;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	String SECRET = "mridul_super_secret_key_for_auth_service_123456";
	
	public Key getSignKey() {
		return Keys.hmacShaKeyFor(SECRET.getBytes());
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	public String generateToken(AuthRequest authRequest) {
		return Jwts.builder()
		.setSubject(authRequest.getUsername())
		.setIssuedAt(new Date())
		.setExpiration(new Date(System.currentTimeMillis() + 86400000) )
		.signWith(getSignKey(), SignatureAlgorithm.HS256)
		.compact();
	}
	
	public Boolean validateToken(String token) {
		try {
			Jwts.parser()
			.setSigningKey(getSignKey())
			.build()
			.parseClaimsJws(token)
			.getBody();
			return true;
		}
		catch(Exception e) {
			return false;
		}
	}

	public String extractUsername(String token) {
		return Jwts.parser()
	            .setSigningKey(getSignKey())
	            .build()
	            .parseClaimsJws(token)
	            .getBody()
	            .getSubject();
	}
	
	
	
}
