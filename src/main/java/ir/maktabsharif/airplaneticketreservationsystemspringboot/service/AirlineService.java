package ir.maktabsharif.airplaneticketreservationsystemspringboot.service;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;

import java.util.Optional;

public interface AirlineService extends BaseService<AirlineCompany,Long> {
    Optional<AirlineCompany> findByUsername(String username);
    AirlineCompany register(String username, String email, String password);
    AirlineCompany register(AirlineRegisterDto airlineRegisterDto);
    AirlineCompany login(String username, String password);

}
