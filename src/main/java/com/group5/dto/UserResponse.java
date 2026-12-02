
package com.group5.dto;

import com.group5.entity.User;

public record UserResponse(
    Integer id,
    String nama,
    String email
) {
    public static UserResponse from(User user) {
        return new UserResponse(
            user.getId(),
            user.getNama(),
            user.getEmail()
        );
    }
}
