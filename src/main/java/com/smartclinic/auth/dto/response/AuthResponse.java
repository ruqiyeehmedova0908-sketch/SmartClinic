package com.smartclinic.auth.dto.response;

public record AuthResponse(
        String accessToken,
        String tokenType
) {
}
