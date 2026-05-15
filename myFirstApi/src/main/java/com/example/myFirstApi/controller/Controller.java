package com.example.myFirstApi.controller;

import com.example.myFirstApi.dto.BusResponseDto;
import com.example.myFirstApi.dto.ConnectionRequestDto;
import com.example.myFirstApi.dto.ConnectionResponseDto;
import com.example.myFirstApi.dto.RequestDto;
import com.example.myFirstApi.service.Service;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class Controller {
    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }

    @GetMapping("/next-bus-time")
    public LocalTime arrivalTime(@RequestParam int busNumber, @RequestParam LocalTime currentTime){
        return service.nextBusTime(busNumber, currentTime);
    }
    @GetMapping("/bus-route")
    public List<String> busRouteApi(@RequestParam int busNumber){
        return service.busRoute(busNumber);
    }

    @PostMapping("/bus")
    public BusResponseDto addBusController(RequestDto dto){
        return service.addBus(dto);
    }

    @GetMapping("/bus-schedule/{busNumber}")
    public List<Map<String,Object>> returnSchedule(@PathVariable int busNumber){
        return service.returnBusSchedule(busNumber);
    }

    @PostMapping("/connection")
    public ConnectionResponseDto returnConnection(@Valid @RequestBody ConnectionRequestDto dto){
        return service.addingConnectionToBus(dto);
    }
    @DeleteMapping("/bus/{busNumber}")
    public void deleteBusByNumber(@PathVariable int busNumber){
        service.deleteBusByNumber(busNumber);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> exceptionHandler(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().stream()
                .map(error -> {
                    errors.put(error.getField(), error.getDefaultMessage());
                    return errors;
                });
        return ResponseEntity.badRequest().body(errors);
    }

}
