package com.linkforge.linkforge_user_service.dto.response;

import com.linkforge.linkforge_user_service.enums.AccountStatus;

import java.time.Instant;
import java.util.UUID;

public record RegisterResponse(
        UUID id,
        String fullName,
        String email,
        AccountStatus accountStatus,
        boolean emailVerified,
        Instant createdAt,
        String message
) {
}
