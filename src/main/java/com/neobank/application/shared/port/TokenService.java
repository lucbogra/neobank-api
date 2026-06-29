package com.neobank.application.shared.port;

import com.neobank.domain.identity.User;

import java.util.UUID;

public interface TokenService {
    String generateToken(User user);
    UUID extractUserId(String token);
    boolean isValid(String token);
}
