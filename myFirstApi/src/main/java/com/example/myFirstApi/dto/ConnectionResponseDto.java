package com.example.myFirstApi.dto;

import java.time.LocalTime;

public record ConnectionResponseDto(
        LocalTime departureTime,
        LocalTime arrivalTime,
        String departureLocation,
        String arrivalLocation,
        int busNumber
) {}
