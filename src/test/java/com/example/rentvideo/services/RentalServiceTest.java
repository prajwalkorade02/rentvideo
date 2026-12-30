package com.example.rentvideo.services;

import com.example.rentvideo.models.User;
import com.example.rentvideo.models.Video;
import com.example.rentvideo.repositories.RentalRepository;
import com.example.rentvideo.repositories.UserRepository;
import com.example.rentvideo.repositories.VideoRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class RentalServiceTest {

    @Mock
    private RentalRepository rentalRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private VideoRepository videoRepository;

    @InjectMocks
    private RentalService rentalService;

    private User user;
    private Video video;

    @BeforeEach
    void setUp() {
        user = new User(
                "customer@gmail.com",
                "encodedPassword",
                "Test",
                "Customer",
                "CUSTOMER"
        );

        user.setId(1L);

        video = new Video(
                "Inception",
                "Christopher Nolan",
                "Sci-Fi"
        );

        ReflectionTestUtils.setField(video, "id", 1L);
    }

    @Test
    void shouldRejectRentalWhenUserAlreadyHasTwoActiveRentals() {

        when(userRepository.findByEmail("customer@gmail.com"))
                .thenReturn(Optional.of(user));

        when(videoRepository.findById(1L))
                .thenReturn(Optional.of(video));

        when(rentalRepository.countByUser_IdAndReturnedAtIsNull(1L))
                .thenReturn(2L);

        assertThrows(
                ResponseStatusException.class,
                () -> rentalService.rentVideo(1L, "customer@gmail.com")
        );

        verify(rentalRepository, never()).save(any());
    }

    @Test
    void shouldRejectRentalWhenVideoIsUnavailable() {

        video.setAvailable(false);

        when(userRepository.findByEmail("customer@gmail.com"))
                .thenReturn(Optional.of(user));

        when(videoRepository.findById(1L))
                .thenReturn(Optional.of(video));

        when(rentalRepository.countByUser_IdAndReturnedAtIsNull(1L))
                .thenReturn(0L);

        assertThrows(
                ResponseStatusException.class,
                () -> rentalService.rentVideo(1L, "customer@gmail.com")
        );

        verify(rentalRepository, never()).save(any());
    }
}