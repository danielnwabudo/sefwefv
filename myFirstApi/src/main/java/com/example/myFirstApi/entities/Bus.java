package com.example.myFirstApi.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Bus {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private int bus_number;

    private String route_id;

    @OneToMany(mappedBy = "bus")
    private List<ConnectionEntity> connection;
}
