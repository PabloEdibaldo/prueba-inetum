package com.prTecnico.inetum.dto;



import java.time.LocalDate;
import java.time.LocalDateTime;


public class JwtResponseDto {
    private String  token;
    private String tokenType;
    private LocalDateTime expiresAt;
    private Long userId;

    public String getToken() {
        return token;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public String getTokenType() {
        return tokenType;
    }

    public Long getUserId() {
        return userId;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public JwtResponseDto(String token, String tokenType, LocalDateTime expiresAt, Long userId) {
        this.token = token;
        this.tokenType = tokenType;
        this.expiresAt = expiresAt;
        this.userId = userId;
    }
}
