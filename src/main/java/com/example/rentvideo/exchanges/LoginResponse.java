package com.example.rentvideo.exchanges;

public record LoginResponse(
        String token,
        String tokenType,
        long expiresIn
) {
}
