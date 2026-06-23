package com.corebackend.domain.auth;

public record ApiResponse<T>(T data, boolean success, String message) {

	public static <T> ApiResponse<T> ok(T data) {
		return new ApiResponse<>(data, true, null);
	}
}
