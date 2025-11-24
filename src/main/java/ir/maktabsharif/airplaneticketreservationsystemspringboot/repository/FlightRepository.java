package ir.maktabsharif.airplaneticketreservationsystemspringboot.repository;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
//    List<Flight> findByDepartureCityContainingAndDestinationCityContaining(
//            String departureCity,
//            String destinationCity);

//    List<Flight> findByAirlineCompany_AirlineIdOrderByDepartureTimeDesc(Long airlineId);

    @Query("SELECT f FROM Flight f WHERE f.airlineCompany.airlineId = :airlineId ORDER BY f.departureTime DESC")
    List<Flight> getFlightsByAirline(@Param("airlineId") Long airlineId);
// ------------------------------------------
    @Query("SELECT f FROM Flight f WHERE " +
            "f.departureCity LIKE %:departure% AND " +
            "f.destinationCity LIKE %:destination%")
    List<Flight> searchFlights(
            @Param("departure") String departure,
            @Param("destination") String destination);
}
