
package com.group5.dto;

public record AuthResponse(
    String token,
    String tokenType,
    Integer userId,
    String nama,
    String email
) {}

