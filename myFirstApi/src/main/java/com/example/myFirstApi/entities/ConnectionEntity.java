package com.example.myFirstApi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ConnectionEntity {

    @Id
    @GeneratedValue
    private Integer id;

    private LocalTime departureTime;

    private LocalTime arrivalTime;

    private String departureLocation;

    private String arrivalLocation;

    @ManyToOne
    @JoinColumn(name = "bus_Id")
    private Bus bus;
}
