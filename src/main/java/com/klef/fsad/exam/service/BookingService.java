package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Booking;

public interface BookingService {

    // Add a new booking
    String addBooking(Booking booking);

    // Delete a booking by ID
    String deleteBooking(Long bookingId);
}
