package ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.UserRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.UserResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserRegisterDto userRegisterDto) {
        User user = User.builder()
                .username(userRegisterDto.username())
                .password(userRegisterDto.password())
                .email(userRegisterDto.email())
                .build();
        return user;
    }

    public UserResponseDto toDto(User user) {
        return new UserResponseDto(
                user.getUserId(),
                user.getUsername(),
                user.getEmail()
        );
    }
}
