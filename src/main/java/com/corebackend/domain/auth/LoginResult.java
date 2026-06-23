package com.corebackend.domain.auth;

public record LoginResult(String accessToken, AuthUser user) {
}
