package com.example.myFirstApi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalTime;

public record ConnectionRequestDto(
        @NotNull
        LocalTime departureTime,

        @NotNull
        LocalTime arrivalTime,

        @NotBlank
        String departureLocation,

        @NotBlank
        String arrivalLocation,

        @NotNull
        Integer bus_Id
) {

}
