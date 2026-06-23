package com.corebackend.LinkLayer;

import com.corebackend.DataResource.AuthProperties;
import com.corebackend.OrchestrationLayer.auth.InvalidCredentialsException;
import com.corebackend.OrchestrationLayer.auth.LoginUseCase;
import com.corebackend.domain.auth.ApiResponse;
import com.corebackend.domain.auth.AuthUser;
import com.corebackend.domain.auth.LoginRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

	private final LoginUseCase loginUseCase;
	private final AuthProperties authProperties;

	public AuthController(LoginUseCase loginUseCase, AuthProperties authProperties) {
		this.loginUseCase = loginUseCase;
		this.authProperties = authProperties;
	}

	@PostMapping("/auth/login")
	public ApiResponse<LoginPayload> login(@RequestBody LoginRequest request) {
		var result = loginUseCase.login(request);
		return ApiResponse.ok(new LoginPayload(result.accessToken(), result.user()));
	}

	@GetMapping("/auth/me")
	public ApiResponse<AuthUser> me(Authentication authentication) {
		var bootstrapUser = authProperties.bootstrapUser();
		return ApiResponse.ok(new AuthUser(
				bootstrapUser.id(),
				bootstrapUser.email(),
				bootstrapUser.fullName(),
				bootstrapUser.roles()));
	}

	@ExceptionHandler(InvalidCredentialsException.class)
	ResponseEntity<ApiResponse<Void>> handleInvalidCredentials(InvalidCredentialsException exception) {
		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(new ApiResponse<>(null, false, exception.getMessage()));
	}

	public record LoginPayload(String accessToken, AuthUser user) {
	}
}
