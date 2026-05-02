package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // JpaRepository provides built-in methods:
    // save() - for adding/updating a booking
    // deleteById() - for deleting a booking by ID
    // findAll() - for retrieving all bookings
    // findById() - for retrieving a booking by ID
}
