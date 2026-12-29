package com.example.rentvideo.controller;

import com.example.rentvideo.exchanges.VideoRequest;
import com.example.rentvideo.exchanges.VideoResponse;
import com.example.rentvideo.services.VideoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    private final VideoService videoService;

    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    // Create a new video
    @PostMapping
    public ResponseEntity<VideoResponse> createVideo(
            @Valid @RequestBody VideoRequest request) {

        VideoResponse response = videoService.createVideo(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all available videos
    @GetMapping
    public ResponseEntity<List<VideoResponse>> getAvailableVideos() {

        List<VideoResponse> videos =
                videoService.getAvailableVideos();

        return ResponseEntity.ok(videos);
    }

    // Get video by ID
    @GetMapping("/{id}")
    public ResponseEntity<VideoResponse> getVideoById(
            @PathVariable Long id) {

        VideoResponse response = videoService.getVideoById(id);

        return ResponseEntity.ok(response);
    }

    // Update video
    @PutMapping("/{id}")
    public ResponseEntity<VideoResponse> updateVideo(
            @PathVariable Long id,
            @Valid @RequestBody VideoRequest request) {

        VideoResponse response =
                videoService.updateVideo(id, request);

        return ResponseEntity.ok(response);
    }

    // Delete video
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(
            @PathVariable Long id) {

        videoService.deleteVideo(id);

        return ResponseEntity.noContent().build();
    }
}
