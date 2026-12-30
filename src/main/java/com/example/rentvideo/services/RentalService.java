package com.example.rentvideo.services;

import com.example.rentvideo.models.Rental;
import com.example.rentvideo.models.User;
import com.example.rentvideo.models.Video;
import com.example.rentvideo.repositories.RentalRepository;
import com.example.rentvideo.repositories.UserRepository;
import com.example.rentvideo.repositories.VideoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final VideoRepository videoRepository;

    public RentalService(
            RentalRepository rentalRepository,
            UserRepository userRepository,
            VideoRepository videoRepository) {

        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
    }

    @Transactional
    public void rentVideo(Long videoId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"
                ));

        Video video = videoRepository.findById(videoId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Video not found"
                ));

        long activeRentals =
                rentalRepository.countByUser_IdAndReturnedAtIsNull(user.getId());

        if (activeRentals >= 2) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A user can have a maximum of two active rentals"
            );
        }

        if (!video.isAvailable()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Video is already rented"
            );
        }

        Rental rental = new Rental(user, video);

        video.setAvailable(false);

        rentalRepository.save(rental);
        videoRepository.save(video);
    }

    @Transactional
    public void returnVideo(Long videoId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"
                ));

        Rental rental = rentalRepository
                .findByUser_IdAndVideo_IdAndReturnedAtIsNull(
                        user.getId(), videoId
                )
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Active rental not found for this user and video"
                ));

        rental.setReturnedAt(java.time.LocalDateTime.now());

        Video video = rental.getVideo();
        video.setAvailable(true);

        rentalRepository.save(rental);
        videoRepository.save(video);
    }
}