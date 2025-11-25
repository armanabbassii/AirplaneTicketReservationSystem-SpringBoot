package ir.maktabsharif.airplaneticketreservationsystemspringboot.controller.airline;


import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightCreateDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper.FlightMapper;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airline")
@RequiredArgsConstructor
public class AirlineFlightController {
    private final FlightMapper flightMapper;
    private final FlightService flightService;

    @PostMapping("/{airlineId}/flight")
    public ResponseEntity<FlightResponseDto> createFlight(
            @PathVariable Long airlineId,
            @RequestBody
            FlightCreateDto flightCreateDto
    ) {
        Flight flight = flightService.addFlight(airlineId, flightCreateDto);
        FlightResponseDto flightResponseDto = new FlightResponseDto(
                flight.getFlightId(),
                flight.getFlightNumber(),
                flight.getDepartureCity(),
                flight.getDestinationCity(),
                flight.getDepartureTime(),
                flight.getArrivalTime(),
                flight.getPrice(),
                flight.getTotalSeats(),
                flight.getAvailableSeats(),
                flight.getType()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(flightResponseDto);
    }

    @GetMapping("/{airlineId}/flight")
    public ResponseEntity<List<FlightResponseDto>> getFlight(
            @PathVariable Long airlineId
    ) {
        List<Flight> flightList = flightService.getFlightsByAirline(airlineId);
        List<FlightResponseDto> response = flightMapper.toDtoList(flightList);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{flightId}")
    public ResponseEntity<FlightResponseDto> getFlightDetails(@PathVariable Long flightId) {
        Flight flight = flightService.getFlightById(flightId);
        return ResponseEntity.ok(flightMapper.toDto(flight));
    }
}






