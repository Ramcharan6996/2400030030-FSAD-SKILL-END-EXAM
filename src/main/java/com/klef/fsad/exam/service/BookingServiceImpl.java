package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public String addBooking(Booking booking) {
        if (booking.getBookingId() == null) {
            return "Booking ID must not be null.";
        }
        
        Optional<Booking> existingBooking = bookingRepository.findById(booking.getBookingId());
        if (existingBooking.isPresent()) {
            return "Booking with ID " + booking.getBookingId() + " already exists.";
        }

        bookingRepository.save(booking);
        return "Booking Added Successfully";
    }

    @Override
    public String deleteBooking(Long bookingId) {
        if (bookingId == null) {
            return "Booking ID must not be null.";
        }

        Optional<Booking> booking = bookingRepository.findById(bookingId);
        if (booking.isPresent()) {
            bookingRepository.deleteById(bookingId);
            return "Booking Deleted Successfully";
        } else {
            return "Booking with ID " + bookingId + " not found.";
        }
    }
}
