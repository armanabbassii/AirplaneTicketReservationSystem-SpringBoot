package ir.maktabsharif.airplaneticketreservationsystemspringboot.service.impl;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightCreateDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper.FlightMapper;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.AirlineRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.FlightRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.FlightService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {
    private final FlightRepository flightRepository;
    private final AirlineRepository airlineRepository;
    private final FlightMapper flightMapper;

    public FlightServiceImpl(FlightRepository flightRepository, AirlineRepository airlineRepository, FlightMapper flightMapper) {
        this.flightRepository = flightRepository;
        this.airlineRepository = airlineRepository;
        this.flightMapper = flightMapper;
    }

    @Override
    public Flight save(Flight entity) {
        return null;
    }

    @Override
    public Optional<Flight> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public List<Flight> findAll() {
        return List.of();
    }

    @Override
    public Flight update(Flight entity, Long aLong) {
        return null;
    }

//    @Override
//    public List<Flight> findByDepartureCityContainingAndDestinationCityContaining(String departureCity, String destinationCity) {
//        return flightRepository.findByDepartureCityContainingAndDestinationCityContaining(departureCity, destinationCity);
//    }

    @Override
    public List<Flight> getFlightsByAirline(Long airlineId) {
        AirlineCompany airlineCompany = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new RuntimeException("airline not found"));
        return flightRepository.getFlightsByAirline(airlineId);

    }

    @Override
    public Flight getFlightById(Long flightId) {
        return flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("flight not found"));
    }

    @Override
    public List<Flight> searchFlights(String departure, String destination) {
        return flightRepository.searchFlights(departure, destination);
    }

    @Override
    public Flight addFlight(Long airlineId, FlightCreateDto dto) {
        AirlineCompany airlineCompany = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new RuntimeException("airline not found"));
        Flight flight = flightMapper.toEntity(dto, airlineCompany);
        return flightRepository.save(flight);
    }

    // -----------------------------------sort section-----------------------------------

    @Override
    public List<Flight> sortedByPriceAsc(String departure, String destination) {

        List<Flight> flighList = flightRepository.searchFlights(departure, destination);

        return flighList.stream()
                .sorted(Comparator.comparingDouble(Flight::getPrice).reversed())
                .toList();
    }

    @Override
    public List<Flight> sortedByPriceDesc(String departure, String destination) {
        List<Flight> flightList = flightRepository.searchFlights(departure, destination);
        return flightList.stream()
                .sorted(Comparator.comparingDouble(Flight::getPrice).reversed())
                .toList();
    }


    @Override
    public List<Flight> sortedByAirlineAsc(String departure, String destination) {
        List<Flight> ticketList = flightRepository.searchFlights(departure, destination);
        return ticketList.stream()
                .sorted(Comparator.comparing(ticket -> ticket.getAirlineCompany().getUsername()))
                .toList();
    }

    @Override
    public List<Flight> sortedByAirlineDesc(String departure, String destination) {
        List<Flight> ticketList = flightRepository.searchFlights(departure, destination);
        return ticketList.stream()
                .sorted(Comparator.comparing((Flight t) -> t.getAirlineCompany()
                                .getUsername())
                        .reversed())
                .toList();
    }

    @Override
    public List<Flight> sortedByRoutAsc(String departure, String destination) {
        List<Flight> ticketList = flightRepository.searchFlights(departure, destination);
        return ticketList.stream()
                .sorted(Comparator.comparing(
                        (Flight t) -> t.getDepartureCity() + t.getDestinationCity(),
                        String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Override
    public List<Flight> sortedByRouteDesc(String departure, String destination) {
        List<Flight> ticketList = flightRepository.searchFlights(departure, destination);
        return ticketList.stream()
                .sorted(Comparator.comparing(
                                (Flight t) -> t.getDepartureCity() + t.getDestinationCity(),
                                String.CASE_INSENSITIVE_ORDER)
                        .reversed())
                .toList();
    }

    @Override
    public List<Flight> selectSortingMethod(String sortBy, String sortOrder, String departure, String destination) {
        boolean asc = "ASC".equalsIgnoreCase(sortOrder);

        return switch (sortBy) {
            case "price" -> asc ?
                    sortedByPriceAsc(departure, destination) :
                    sortedByPriceDesc(departure, destination);
            case "airline" -> asc ?
                    sortedByAirlineAsc(departure, destination) :
                    sortedByAirlineDesc(departure, destination);
            case "route" -> asc ?
                    sortedByRoutAsc(departure, destination) :
                    sortedByRouteDesc(departure, destination);
            default -> asc ?
                    sortedByRoutAsc(departure, destination) :
                    sortedByRouteDesc(departure, destination);
        };
    }


}
