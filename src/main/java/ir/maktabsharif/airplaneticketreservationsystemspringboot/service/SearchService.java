package ir.maktabsharif.airplaneticketreservationsystemspringboot.service;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface SearchService {
    List<Flight> searchByType(String type);

    List<Flight> searchByDateAndDestination(
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            String departureCity,
            String destinationCity
    );

    List<Flight> filterByPriceAndCapacity(Double price, int capacity);

}
