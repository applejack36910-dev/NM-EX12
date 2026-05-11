package com.example.ex12.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

import com.example.ex12.entity.Train;

@Repository
public interface TrainRepository extends JpaRepository<Train, Long> {
    List<Train> findBySourceAndDestination(String source, String destination);
    List<Train> findByClassType(String classType);
    List<Train> findByAvailableSeatsGreaterThan(Integer seats);
}