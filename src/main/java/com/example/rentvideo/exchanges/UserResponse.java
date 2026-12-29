
package com.example.rentvideo.exchanges;

public record UserResponse(
        Long id,
        String email,
        String firstName,
        String lastName,
        String role
) {
}
