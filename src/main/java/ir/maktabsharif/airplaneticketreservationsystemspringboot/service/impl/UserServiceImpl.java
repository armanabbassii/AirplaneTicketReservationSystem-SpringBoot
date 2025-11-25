package ir.maktabsharif.airplaneticketreservationsystemspringboot.service.impl;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.UserRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.User;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.UserRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.UserService;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.util.PasswordUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User register(UserRegisterDto userRegisterDto) {
        if (userRegisterDto.username() == null || userRegisterDto.password() == null) {
            throw new RuntimeException("Required Fields missing null");
        }
        if (userRepository.findByUsername(userRegisterDto.username()).isPresent()) {
            throw new RuntimeException("username is exist, please choose another username");
        }
        String hashedPassword = PasswordUtil.encode(userRegisterDto.password());
        User user = User.builder()
                .username(userRegisterDto.username())
                .password(hashedPassword)
                .email(userRegisterDto.email())
                .build();
        return userRepository.save(user);
    }

    @Override
    public User login(String username, String password) {
        if (username == null || password == null) {
            throw new RuntimeException("Invalid username or password");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("invalid username"));

        if (!PasswordUtil.verify(password, user.getPassword())) {
            throw new RuntimeException("invalid password");
        }
        return user;
    }

    @Override
    public User save(User entity) {
        return userRepository.save(entity);
    }

    @Override
    public Optional<User> findById(Long aLong) {
        return userRepository.findById(aLong);
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public List<User> findAll() {
        return List.of();
    }

    @Override
    public User update(User entity, Long aLong) {
        return null;
    }
}
