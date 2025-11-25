package ir.maktabsharif.airplaneticketreservationsystemspringboot.service;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.UserRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.User;

import java.util.Optional;

public interface UserService extends BaseService<User, Long> {
    Optional<User> findByUsername(String username);
    User register(UserRegisterDto userRegisterDto);
    User login(String username, String password);
}
