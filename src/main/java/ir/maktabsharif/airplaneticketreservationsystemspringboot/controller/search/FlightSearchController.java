
package ir.maktabsharif.airplaneticketreservationsystemspringboot.controller.search;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper.FlightMapper;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.FlightService;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightSearchController {

    private final SearchService searchService;
    private final FlightMapper flightMapper;
    private final FlightService flightService;

    @GetMapping("/search/type")
    public ResponseEntity<List<FlightResponseDto>> searchByType(
            @RequestParam String type
    ) {
        return ResponseEntity.ok(flightMapper.toDtoList(searchService.searchByType(type))
        );
    }

    @GetMapping("/search/date")
    public ResponseEntity<List<FlightResponseDto>> searchByDateAndDestination(
            @RequestParam LocalDateTime departureTime,
            @RequestParam LocalDateTime arrivalTime,
            @RequestParam String departureCity,
            @RequestParam String destinationCity

    ) {
        return ResponseEntity.ok(
                flightMapper.toDtoList(searchService.searchByDateAndDestination(
                        departureTime,
                        arrivalTime,
                        departureCity,
                        destinationCity)));
    }

    @GetMapping("/price-capacity")
    public ResponseEntity<List<FlightResponseDto>> filterByPriceAndCapacity(
            @RequestParam double price,
            @RequestParam int capacity
    ) {
        return ResponseEntity.ok(
                flightMapper.toDtoList(searchService.filterByPriceAndCapacity(price, capacity)));
    }

    @GetMapping("/{flightId}")
    public ResponseEntity<FlightResponseDto> getFlightById(
            @PathVariable Long flightId) {
        Flight flight = flightService.getFlightById(flightId);
        return ResponseEntity.ok(flightMapper.toDto(flight));
    }
}
