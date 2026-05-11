package com.example.ex12.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.example.ex12.entity.Booking;
import com.example.ex12.repository.BookingRepository;

@Service
public class BookingService {
    @Autowired private BookingRepository bookingRepository;

    public Booking bookTicket(Booking booking) {
        booking.setStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() { return bookingRepository.findAll(); }
    public List<Booking> getByTrain(Long trainId) { return bookingRepository.findByTrainId(trainId); }
    public List<Booking> getByPassenger(String name) { return bookingRepository.findByPassengerName(name); }

    public String cancelBooking(Long id) {
        Booking b = bookingRepository.findById(id).orElseThrow();
        b.setStatus("CANCELLED");
        bookingRepository.save(b);
        return "Booking cancelled: " + id;
    }
} // <--- Added the missing closing brace!