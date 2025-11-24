package ir.maktabsharif.airplaneticketreservationsystemspringboot.dto;

import java.time.LocalDateTime;

public record FlightResponseDto(
        Long id,
        String flightNumber,
        String departureCity,
        String destinationCity,
        LocalDateTime departureTime,
        LocalDateTime arrivalTime,
        Double price,
        Integer totalSeats,
        Integer availableSeats,
        String aircraftType) {
}
