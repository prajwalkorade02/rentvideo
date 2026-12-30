package com.example.rentvideo.controller;

import com.example.rentvideo.services.RentalService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/videos")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    // Rent a video
    @PostMapping("/{videoId}/rent")
    public ResponseEntity<String> rentVideo(
            @PathVariable Long videoId,
            Authentication authentication) {

        rentalService.rentVideo(
                videoId,
                authentication.getName()
        );

        return ResponseEntity.ok("Video rented successfully");
    }

    // Return a rented video
    @PostMapping("/{videoId}/return")
    public ResponseEntity<String> returnVideo(
            @PathVariable Long videoId,
            Authentication authentication) {

        rentalService.returnVideo(
                videoId,
                authentication.getName()
        );

        return ResponseEntity.ok("Video returned successfully");
    }
}