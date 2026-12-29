
package com.example.rentvideo.services;

import com.example.rentvideo.exchanges.VideoRequest;
import com.example.rentvideo.exchanges.VideoResponse;
import com.example.rentvideo.models.Video;
import com.example.rentvideo.repositories.VideoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VideoService {

    private final VideoRepository videoRepository;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    // Create a new video
    public VideoResponse createVideo(VideoRequest request) {

        Video video = new Video(
                request.getTitle(),
                request.getDirector(),
                request.getGenre()
        );

        Video savedVideo = videoRepository.save(video);

        return mapToResponse(savedVideo);
    }

    // Get all available videos
    public List<VideoResponse> getAvailableVideos() {

        return videoRepository.findByAvailableTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get video by ID
    public VideoResponse getVideoById(Long id) {

        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Video not found with id: " + id
                ));

        return mapToResponse(video);
    }

    // Update an existing video
    public VideoResponse updateVideo(Long id, VideoRequest request) {

        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Video not found with id: " + id
                ));

        video.setTitle(request.getTitle());
        video.setDirector(request.getDirector());
        video.setGenre(request.getGenre());

        Video updatedVideo = videoRepository.save(video);

        return mapToResponse(updatedVideo);
    }

    // Delete a video
    public void deleteVideo(Long id) {

        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Video not found with id: " + id
                ));

        videoRepository.delete(video);
    }

    // Convert Entity to Response DTO
    private VideoResponse mapToResponse(Video video) {

        return new VideoResponse(
                video.getId(),
                video.getTitle(),
                video.getDirector(),
                video.getGenre(),
                video.isAvailable()
        );
    }
}
