package com.fastorderhub.api.dto.auth;

public record LoginResponse(
        String accessToken,
        String tokenType,
        long expiresIn,
        UserSummary user
) {
    public record UserSummary(Long id, String nome, String perfil) {}
}
