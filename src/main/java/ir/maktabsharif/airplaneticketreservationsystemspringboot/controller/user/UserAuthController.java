package ir.maktabsharif.airplaneticketreservationsystemspringboot.controller.user;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.*;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper.UserMapper;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.User;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user/auth")
@RequiredArgsConstructor
public class UserAuthController {
    private final UserMapper userMapper;
    private final UserService userService;


    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(
            @RequestBody
            UserRegisterDto userRegisterDto) {
        User entity = userService.register(userRegisterDto);
        UserResponseDto response = userMapper.toDto(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(
            @RequestBody UserLoginDto userLoginDto) {
        User entity = userService.login(userLoginDto.username(), userLoginDto.password());
        UserResponseDto response = userMapper.toDto(entity);
        return ResponseEntity.ok(response);
    }
}
