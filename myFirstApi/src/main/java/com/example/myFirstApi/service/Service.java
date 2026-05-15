package com.example.myFirstApi.service;

import com.example.myFirstApi.dto.BusResponseDto;
import com.example.myFirstApi.dto.ConnectionRequestDto;
import com.example.myFirstApi.dto.ConnectionResponseDto;
import com.example.myFirstApi.dto.RequestDto;
import com.example.myFirstApi.entities.Bus;
import com.example.myFirstApi.entities.ConnectionEntity;
import com.example.myFirstApi.mapper.Mapper;
import com.example.myFirstApi.repositories.BusRepository;
import com.example.myFirstApi.repositories.ConnectionRepository;

import java.io.Serializable;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@org.springframework.stereotype.Service
public class Service {
    private final BusRepository repository;
    private final ConnectionRepository connectionRepository;
    private final Mapper mapper;

    public Service(BusRepository repository, ConnectionRepository connectionRepository, Mapper mapper) {
        this.repository = repository;
        this.connectionRepository = connectionRepository;
        this.mapper = mapper;
    }
    public ConnectionResponseDto addingConnectionToBus(ConnectionRequestDto dto){
        ConnectionEntity connection = createConnection(dto);
        return mapper.entityToDto(connection);
    }

    public void deleteBusByNumber(int busNumber){
        repository.deleteByBusNumber(busNumber);
    }

    public BusResponseDto addBus(RequestDto dto){
        Bus bus = mapper.convertDtoToBus(dto);
        return mapper.convertBusToDto(bus);
    }
    public LocalTime nextBusTime(int busNumber, LocalTime currentTime) {
        Bus bus = repository.findByBusNumber(busNumber).orElseThrow(()-> new RuntimeException("Bus is not found"));
        return bus.getConnection().stream()
                .map(ConnectionEntity::getDepartureTime)
                .filter(localTime -> localTime.isAfter(currentTime))
                .sorted()
                .findFirst()
                .orElseThrow(()->new RuntimeException("No more buses today"));
    }
    public LocalTime busArrivalTime(int busNumber, LocalTime currentTime){
        return connectionRepository.findByBusBusNumberAndDepartureTimeAfter(busNumber,currentTime).stream()
                .map(ConnectionEntity::getDepartureTime)
                .sorted()
                .findFirst()
                .orElseThrow(()-> new RuntimeException("No more buses today"));
    }

    public List<Map<String, Object>>returnBusSchedule(int busNumber){
        return connectionRepository.findByBusBusNumber(busNumber)
                .stream()
                .map(connection -> {
                    Map<String, Object> map = new HashMap<>();
                        map.put("BusId", connection.getBus().getId());
                                map.put("BusRoute", connection.getBus().getRoute_id());
                                map.put("ArrivalLocation", connection.getArrivalLocation());
                                map.put("arrivalTime", connection.getArrivalTime());
                                map.put("departureLocation", connection.getDepartureLocation());
                                map.put("departureTime", connection.getDepartureTime());
                                return map;
                })
                .toList();
    }

    public ConnectionEntity createConnection(ConnectionRequestDto dto){
        ConnectionEntity connection = mapper.dtoToConnectionEntity(dto);
        Bus bus = repository.findById(dto.bus_Id()).orElseThrow(()-> new RuntimeException("Bus not found"));
        connection.setBus(bus);
        return connectionRepository.save(connection);
    }
    public List<String> busRoute(int busNumber){
        return connectionRepository.findByBusBusNumber(busNumber).stream()
                .map(connection -> connection.getDepartureLocation() + " -> " + connection.getArrivalLocation()).toList();
    }
    public List<Map<String, Object>> busRouteUsingMap(int busNumber){

        return connectionRepository.findByBusBusNumber(busNumber)
                .stream()
                .map(connection -> {

                    Map<String, Object> map = new HashMap<>();

                    map.put("busId", connection.getBus().getId());
                    map.put("departure", connection.getDepartureLocation());
                    map.put("arrival", connection.getArrivalLocation());

                    return map;
                })
                .toList();
    }
}

