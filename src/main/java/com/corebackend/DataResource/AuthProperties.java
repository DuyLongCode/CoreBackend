package com.corebackend.DataResource;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security")
public record AuthProperties(Jwt jwt, BootstrapUser bootstrapUser) {

	public record Jwt(String secret, int expirationMinutes) {
	}

	public record BootstrapUser(String id, String email, String password, String fullName, List<String> roles) {
	}
}
