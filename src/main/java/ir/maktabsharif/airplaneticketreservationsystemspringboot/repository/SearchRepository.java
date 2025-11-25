package ir.maktabsharif.airplaneticketreservationsystemspringboot.repository;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface SearchRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByTypeIgnoreCase(String type);

    List<Flight> findByDepartureTimeBetweenAndDepartureCityAndDestinationCity(
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            String departureCity,
            String destinationCity
    );

    List<Flight> findByPriceLessThanEqualAndTotalSeatsLessThanEqual(Double price, int capacity);

}
