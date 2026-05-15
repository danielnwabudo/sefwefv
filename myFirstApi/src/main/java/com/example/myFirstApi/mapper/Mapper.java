package com.example.myFirstApi.mapper;

import com.example.myFirstApi.dto.BusResponseDto;
import com.example.myFirstApi.dto.ConnectionRequestDto;
import com.example.myFirstApi.dto.ConnectionResponseDto;
import com.example.myFirstApi.dto.RequestDto;
import com.example.myFirstApi.entities.Bus;
import com.example.myFirstApi.entities.ConnectionEntity;
import org.springframework.stereotype.Component;

@Component
public class Mapper {
    public Bus convertDtoToBus(RequestDto dto){
        Bus bus = new Bus();
        bus.setBus_number(dto.busNumber());
        bus.setRoute_id(dto.routeId());
        return bus;
    }
    public ConnectionEntity dtoToConnectionEntity(ConnectionRequestDto dto){
        ConnectionEntity connection = new ConnectionEntity();
        connection.setDepartureTime(dto.departureTime());
        connection.setArrivalTime(dto.arrivalTime());
        connection.setDepartureLocation(dto.departureLocation());
        connection.setArrivalLocation(dto.arrivalLocation());
        return connection;
    }

    public BusResponseDto convertBusToDto(Bus bus){
        return new BusResponseDto(bus.getBus_number(), bus.getRoute_id());
    }
    public ConnectionResponseDto entityToDto(ConnectionEntity entity){
        return new ConnectionResponseDto(entity.getDepartureTime(),
                entity.getArrivalTime(),
                entity.getDepartureLocation(),
                entity.getArrivalLocation(),
                entity.getId());

    }
}
