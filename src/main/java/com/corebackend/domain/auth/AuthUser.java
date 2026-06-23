package com.corebackend.domain.auth;

import java.util.List;

public record AuthUser(String id, String email, String fullName, List<String> roles) {
}
