package ir.maktabsharif.airplaneticketreservationsystemspringboot.service.impl;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.AirlineRegisterDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.AirlineRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.AirlineService;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.util.PasswordUtil;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AirlineServiceImpl implements AirlineService {
    private final AirlineRepository airlineRepository;

    public AirlineServiceImpl(AirlineRepository airlineRepository) {
        this.airlineRepository = airlineRepository;
    }

    @Override
    public AirlineCompany register(String username, String email, String password) {
        if (username == null || password == null) {
            throw new RuntimeException("Required Fields missing null");
        }
        if (airlineRepository.findByUsername(username) != null) {
            throw new RuntimeException("username is exist, please choose another username");
        }
        String hashedPassword = PasswordUtil.encode(password);
        AirlineCompany airlineCompany = AirlineCompany.builder()
                .username(username)
                .password(hashedPassword)
                .email(email)
                .build();
        return airlineRepository.save(airlineCompany);
    }

    @Override
    public AirlineCompany register(AirlineRegisterDto airlineRegisterDto) {
        if (airlineRegisterDto.username() == null || airlineRegisterDto.password() == null) {
            throw new RuntimeException("Required Fields missing null");
        }
        if (airlineRepository.findByUsername(airlineRegisterDto.username()).isPresent()) {
            throw new RuntimeException("username is exist, please choose another username");
        }
        String hashedPassword = PasswordUtil.encode(airlineRegisterDto.password());
        AirlineCompany airlineCompany = AirlineCompany.builder()
                .username(airlineRegisterDto.username())
                .password(hashedPassword)
                .email(airlineRegisterDto.email())
                .build();
        return airlineRepository.save(airlineCompany);
    }

    @Override
    public AirlineCompany login(String username, String password) {
        if (username == null || password == null) {
            throw new RuntimeException("Invalid username or password");
        }

        AirlineCompany ac = airlineRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("invalid username"));

        if (!PasswordUtil.verify(password, ac.getPassword())) {
            throw new RuntimeException("invalid password");
        }
        return ac;
    }

    @Override
    public AirlineCompany save(AirlineCompany entity) {
        return airlineRepository.save(entity);
    }

    @Override
    public Optional<AirlineCompany> findById(Long aLong) {
        return airlineRepository.findById(aLong);
    }

    @Override
    public void deleteById(Long aLong) {
    }

    @Override
    public List<AirlineCompany> findAll() {
        return List.of();
    }

    @Override
    public AirlineCompany update(AirlineCompany entity, Long aLong) {
        return null;
    }

    @Override
    public Optional<AirlineCompany> findByUsername(String username) {
        return airlineRepository.findByUsername(username);
    }
}
