package com.neobank.application.identity.queries.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        String fullName,
        String email,
        String status
) {}
