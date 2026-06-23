package com.corebackend.domain.auth;

import java.util.List;

public record LoginRequest(String email, String password) {
}
