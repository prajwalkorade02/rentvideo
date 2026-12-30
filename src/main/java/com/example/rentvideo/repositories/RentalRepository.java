package com.example.rentvideo.repositories;

import com.example.rentvideo.models.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

    // Count active rentals for a particular customer
    long countByUser_IdAndReturnedAtIsNull(Long userId);

    // Check whether a particular video is already rented
    boolean existsByVideo_IdAndReturnedAtIsNull(Long videoId);

    // Find an active rental belonging to a particular customer
    Optional<Rental> findByUser_IdAndVideo_IdAndReturnedAtIsNull(
            Long userId, Long videoId
    );
}