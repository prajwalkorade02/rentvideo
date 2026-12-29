package com.example.rentvideo.exchanges;

public record VideoResponse(
        Long id,
        String title,
        String director,
        String genre,
        boolean available
) {
}