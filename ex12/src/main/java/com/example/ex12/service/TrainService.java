package com.example.ex12.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.example.ex12.entity.Train;
import com.example.ex12.repository.TrainRepository;

@Service
public class TrainService {
    @Autowired private TrainRepository trainRepository;

    public Train addTrain(Train train) { return trainRepository.save(train); }
    public List<Train> getAllTrains() { return trainRepository.findAll(); }
    public Train getTrainById(Long id) { return trainRepository.findById(id).orElseThrow(); }

    public Train updateTrain(Long id, Train updated) {
        Train t = trainRepository.findById(id).orElseThrow();
        t.setTrainNumber(updated.getTrainNumber());
        t.setName(updated.getName());
        t.setSource(updated.getSource());
        t.setDestination(updated.getDestination());
        t.setDepartureTime(updated.getDepartureTime());
        t.setAvailableSeats(updated.getAvailableSeats());
        t.setClassType(updated.getClassType());
        t.setFare(updated.getFare());
        return trainRepository.save(t);
    }

    public String deleteTrain(Long id) { trainRepository.deleteById(id); return "Train deleted: " + id; }
    public List<Train> searchByRoute(String src, String dest) { return trainRepository.findBySourceAndDestination(src, dest); }
    public List<Train> getByClass(String classType) { return trainRepository.findByClassType(classType); }
}