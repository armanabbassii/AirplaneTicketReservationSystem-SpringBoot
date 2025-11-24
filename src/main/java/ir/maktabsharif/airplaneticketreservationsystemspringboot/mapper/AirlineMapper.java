package ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import org.springframework.stereotype.Component;

@Component
public class AirlineMapper {
    public AirlineCompany toEntity(AirlineRegisterDto airlineRegisterDto) {
        AirlineCompany airlineCompany = AirlineCompany.builder()
                .username(airlineRegisterDto.username())
                .password(airlineRegisterDto.password())
                .email(airlineRegisterDto.email())
                .build();
        return airlineCompany;
    }

    public AirlineResponseDto toDto(AirlineCompany airlineCompany) {
        return new AirlineResponseDto(
                airlineCompany.getAirlineId(),
                airlineCompany.getUsername(),
                airlineCompany.getEmail()
        );
    }
}
