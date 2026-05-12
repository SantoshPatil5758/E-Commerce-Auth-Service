package com.hotel.management.authservice.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.Set;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.hotel.management.authservice.entity.Role;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Component
public class JwtUtil {
	@Value("${security.jwt.secret-key}")
	private String secret;
	@Value("${security.jwt.expiration-time}")
	private long expirationTime;
	private Key key;

	@PostConstruct
	public void init() {
		if (secret == null || secret.length() < 32) {
			throw new IllegalStateException("JWT secret key must be at least 32 characters long");
		}
		key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}

	public String generateToken(String userName, Set<Role> roles) {
		return Jwts.builder().setSubject(userName).claim("roles", roles.stream().map(Enum::name) // <-- VERY IMPORTANT
				.toList()).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis() + expirationTime))
				.signWith(key, SignatureAlgorithm.HS256).compact();
	}

	public Claims extractClaims(String token) {
		try {
			return Jwts.parser().setSigningKey(key).parseClaimsJws(token).getBody();
		} catch (ExpiredJwtException ex) {
			throw new com.hotel.management.authservice.exception.ExpiredJwtTokenException("JWT token has expired");
		} catch (JwtException ex) {
			throw new com.hotel.management.authservice.exception.InvalidJwtException("Invalid JWT token");
		}
	}
}
