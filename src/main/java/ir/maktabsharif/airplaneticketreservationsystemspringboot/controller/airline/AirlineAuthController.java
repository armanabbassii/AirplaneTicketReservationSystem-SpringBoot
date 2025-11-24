package ir.maktabsharif.airplaneticketreservationsystemspringboot.controller.airline;


import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineLoginDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper.AirlineMapper;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.AirlineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/airline/auth")
@RequiredArgsConstructor
public class AirlineAuthController {
    public final AirlineMapper airlineMapper;
    private final AirlineService airlineService;

    @PostMapping("/register")
    public ResponseEntity<AirlineResponseDto> register(
            @RequestBody
            AirlineRegisterDto airlineRegisterDto) {
        AirlineCompany entity = airlineService.register(airlineRegisterDto);
        AirlineResponseDto response = airlineMapper.toDto(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AirlineResponseDto> login(
            @RequestBody AirlineLoginDto airlineLoginDto) {
        AirlineCompany entity = airlineService.login(airlineLoginDto.username(), airlineLoginDto.password());
        AirlineResponseDto response = airlineMapper.toDto(entity);
        return ResponseEntity.ok(response);
    }
}
