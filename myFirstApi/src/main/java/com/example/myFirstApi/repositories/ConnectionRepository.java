package com.example.myFirstApi.repositories;

import com.example.myFirstApi.entities.ConnectionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalTime;
import java.util.List;

public interface ConnectionRepository extends JpaRepository<ConnectionEntity, Integer> {
    List<ConnectionEntity> findByBusBusNumberAndDepartureTimeAfter(
            int busNumber,
            LocalTime currentTime
    );

   List<ConnectionEntity> findByBusBusNumber(int busNumber);
}
