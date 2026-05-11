package com.example.ex12.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "train")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Train {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String trainNumber;
    private String name;
    private String source;
    private String destination;
    private String departureTime;
    private Integer availableSeats;
    private String classType;
    private Double fare;
}