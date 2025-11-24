package ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightCreateDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
@Component
public class FlightMapper {
    public Flight toEntity(FlightCreateDto dto, AirlineCompany airlineCompany) {
        Flight flight = Flight.builder()
                .flightNumber(dto.flightNumber())
                .departureCity(dto.departureCity())
                .destinationCity(dto.destinationCity())
                .departureTime(dto.departureTime())
                .arrivalTime(dto.arrivalTime())
                .price(dto.price())
                .totalSeats(dto.totalSeats())
                .availableSeats(dto.totalSeats())
                .aircraftType(dto.aircraftType())
                .airlineCompany(airlineCompany)
                .build();
        return flight;
    }

    public FlightResponseDto toDto(Flight flight) {
        return new FlightResponseDto(
                flight.getFlightId(),
                flight.getFlightNumber(),
                flight.getDepartureCity(),
                flight.getDestinationCity(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getPrice(),
                flight.getTotalSeats(),
                flight.getAvailableSeats(),
                flight.getAircraftType()
        );
    }

    public List<FlightResponseDto> toDtoList(List<Flight> flightList) {
        return flightList.stream().map(this::toDto).toList();
    }


}
