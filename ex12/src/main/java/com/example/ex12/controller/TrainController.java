package com.example.ex12.controller; // <-- This was missing!

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List; 

import com.example.ex12.entity.Train;
import com.example.ex12.service.TrainService;

@RestController
@RequestMapping("/trains")
public class TrainController {
    @Autowired TrainService trainService;

    @PostMapping public Train add(@RequestBody Train train) { return trainService.addTrain(train); }
    @GetMapping public List<Train> getAll() { return trainService.getAllTrains(); }
    @GetMapping("/{id}") public Train getById(@PathVariable Long id) { return trainService.getTrainById(id); }
    @PutMapping("/{id}") public Train update(@PathVariable Long id, @RequestBody Train train) { return trainService.updateTrain(id, train); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { return trainService.deleteTrain(id); }

    @GetMapping("/search")
    public List<Train> search(@RequestParam String source, @RequestParam String destination) {
        return trainService.searchByRoute(source, destination);
    }

    @GetMapping("/class/{classType}")
    public List<Train> getByClass(@PathVariable String classType) { return trainService.getByClass(classType); }
}