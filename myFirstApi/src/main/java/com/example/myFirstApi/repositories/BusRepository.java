package com.example.myFirstApi.repositories;

import com.example.myFirstApi.entities.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BusRepository extends JpaRepository<Bus, Integer> {
   Optional<Bus> findByBusNumber(int busNumber);
    void deleteByBusNumber(int busNumber);
}
