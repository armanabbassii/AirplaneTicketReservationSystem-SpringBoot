package ir.maktabsharif.airplaneticketreservationsystemspringboot.service;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightCreateDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FlightService extends BaseService<Flight, Long> {
//    List<Flight> findByDepartureCityContainingAndDestinationCityContaining(
//            String departureCity,
//            String destinationCity);

    @Query("SELECT f FROM Flight f WHERE " +
            "f.departureCity LIKE %:departure% AND " +
            "f.destinationCity LIKE %:destination%")
    List<Flight> searchFlights(
            @Param("departure") String departure,
            @Param("destination") String destination);

    List<Flight> sortedByPriceAsc(String departure, String destination);

    List<Flight> sortedByPriceDesc(String departure, String destination);

    List<Flight> sortedByAirlineAsc(String departure, String destination);

    List<Flight> sortedByAirlineDesc(String departure, String destination);

    List<Flight> sortedByRoutAsc(String departure, String destination);

    List<Flight> sortedByRouteDesc(String departure, String destination);

    List<Flight> selectSortingMethod(String sortBy, String sortOrder, String departure, String destination);

    Flight addFlight(Long airlineId, FlightCreateDto dto);
     List<Flight> getFlightsByAirline(Long airlineId);

}
