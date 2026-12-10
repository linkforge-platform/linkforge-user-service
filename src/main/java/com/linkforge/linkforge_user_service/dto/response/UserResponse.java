package com.linkforge.linkforge_user_service.dto.response;

import com.linkforge.linkforge_user_service.enums.AccountStatus;
import com.linkforge.linkforge_user_service.enums.Role;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        String fullName,
        String email,
        Role role,
        AccountStatus accountStatus,
        boolean emailVerified,
        Instant createdAt,
        Instant updatedAt
) {
}
