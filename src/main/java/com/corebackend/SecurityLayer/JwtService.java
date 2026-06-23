package com.corebackend.SecurityLayer;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import com.corebackend.DataResource.AuthProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

	private final AuthProperties authProperties;
	private final SecretKey secretKey;

	public JwtService(AuthProperties authProperties) {
		this.authProperties = authProperties;
		this.secretKey = Keys.hmacShaKeyFor(authProperties.jwt().secret().getBytes(StandardCharsets.UTF_8));
	}

	public String generateAccessToken(String userId, String email, List<String> roles) {
		var now = Instant.now();
		var expiresAt = now.plusSeconds(authProperties.jwt().expirationMinutes() * 60L);
		return Jwts.builder()
				.subject(userId)
				.claim("email", email)
				.claim("roles", roles)
				.issuedAt(Date.from(now))
				.expiration(Date.from(expiresAt))
				.signWith(secretKey)
				.compact();
	}

	public Authentication parseAuthentication(String token) {
		Claims claims = Jwts.parser()
				.verifyWith(secretKey)
				.build()
				.parseSignedClaims(token)
				.getPayload();

		@SuppressWarnings("unchecked")
		var roles = (List<String>) claims.get("roles", List.class);
		var authorities = roles.stream()
				.map(role -> new SimpleGrantedAuthority("ROLE_" + role))
				.toList();

		return new UsernamePasswordAuthenticationToken(claims.getSubject(), null, authorities);
	}

	public boolean isValid(String token) {
		try {
			parseAuthentication(token);
			return true;
		}
		catch (RuntimeException exception) {
			return false;
		}
	}
}
