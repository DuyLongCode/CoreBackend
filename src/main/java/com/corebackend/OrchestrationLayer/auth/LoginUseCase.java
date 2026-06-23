package com.corebackend.OrchestrationLayer.auth;

import com.corebackend.DataResource.AuthProperties;
import com.corebackend.domain.auth.AuthUser;
import com.corebackend.domain.auth.LoginRequest;
import com.corebackend.domain.auth.LoginResult;
import com.corebackend.SecurityLayer.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

@Service
public class LoginUseCase {

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;
	private final AuthProperties authProperties;

	public LoginUseCase(
			AuthenticationManager authenticationManager,
			JwtService jwtService,
			AuthProperties authProperties) {
		this.authenticationManager = authenticationManager;
		this.jwtService = jwtService;
		this.authProperties = authProperties;
	}

	public LoginResult login(LoginRequest request) {
		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.email(), request.password()));
		}
		catch (AuthenticationException exception) {
			throw new InvalidCredentialsException("Invalid email or password");
		}

		var bootstrapUser = authProperties.bootstrapUser();
		var user = new AuthUser(
				bootstrapUser.id(),
				bootstrapUser.email(),
				bootstrapUser.fullName(),
				bootstrapUser.roles());
		var accessToken = jwtService.generateAccessToken(user.id(), user.email(), user.roles());
		return new LoginResult(accessToken, user);
	}
}
