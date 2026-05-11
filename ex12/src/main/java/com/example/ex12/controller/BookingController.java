package com.example.ex12.controller; // <-- This was missing!

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List; 

import com.example.ex12.entity.Booking; 
import com.example.ex12.service.BookingService; 

@RestController
@RequestMapping("/bookings")
public class BookingController {
    @Autowired BookingService bookingService;

    @PostMapping public Booking book(@RequestBody Booking booking) { return bookingService.bookTicket(booking); }
    @GetMapping public List<Booking> getAll() { return bookingService.getAllBookings(); }
    @GetMapping("/train/{trainId}") public List<Booking> getByTrain(@PathVariable Long trainId) { return bookingService.getByTrain(trainId); }
    @GetMapping("/passenger/{name}") public List<Booking> getByPassenger(@PathVariable String name) { return bookingService.getByPassenger(name); }
    @PatchMapping("/cancel/{id}") public String cancel(@PathVariable Long id) { return bookingService.cancelBooking(id); }
}