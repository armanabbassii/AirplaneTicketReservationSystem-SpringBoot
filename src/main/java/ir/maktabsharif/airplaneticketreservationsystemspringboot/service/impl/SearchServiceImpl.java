package ir.maktabsharif.airplaneticketreservationsystemspringboot.service.impl;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.FlightRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.SearchRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SearchServiceImpl implements SearchService {
    private final SearchRepository searchRepository;

    public SearchServiceImpl(SearchRepository searchRepository) {
        this.searchRepository = searchRepository;
    }


    @Override
    public List<Flight> searchByType(String type) {
        return searchRepository.findByTypeIgnoreCase(type);

    }

    @Override
    public List<Flight> searchByDateAndDestination(
            LocalDateTime departureTime,
            LocalDateTime arrivalTime,
            String departureCity,
            String destinationCity) {
        return searchRepository.findByDepartureTimeBetweenAndDepartureCityAndDestinationCity(
                departureTime,
                arrivalTime,
                departureCity,
                destinationCity
        );
    }

    @Override
    public List<Flight> filterByPriceAndCapacity(Double price, int capacity) {
        return searchRepository.findByPriceLessThanEqualAndTotalSeatsLessThanEqual(price, capacity);
    }
}
