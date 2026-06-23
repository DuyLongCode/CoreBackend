package com.corebackend.DataResource;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableConfigurationProperties(AuthProperties.class)
public class AuthConfig {

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	UserDetailsService userDetailsService(AuthProperties properties, PasswordEncoder passwordEncoder) {
		var bootstrapUser = properties.bootstrapUser();
		var roles = bootstrapUser.roles().toArray(String[]::new);
		var user = User.withUsername(bootstrapUser.email())
				.password(passwordEncoder.encode(bootstrapUser.password()))
				.roles(roles)
				.build();
		return new InMemoryUserDetailsManager(user);
	}
}
