package com.example.ex12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import com.example.ex12.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByTrainId(Long trainId);
    List<Booking> findByPassengerName(String passengerName);
    List<Booking> findByStatus(String status);
}