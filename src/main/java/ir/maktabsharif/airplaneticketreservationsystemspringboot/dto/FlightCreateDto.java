package ir.maktabsharif.airplaneticketreservationsystemspringboot.dto;

import java.time.LocalDateTime;

public record FlightCreateDto(String flightNumber,
                              String departureCity,
                              String destinationCity,
                              LocalDateTime departureTime,
                              LocalDateTime arrivalTime,
                              Double price,
                              Integer totalSeats,
                              String aircraftType) {
}
