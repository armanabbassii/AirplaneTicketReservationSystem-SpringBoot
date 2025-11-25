package ir.maktabsharif.airplaneticketreservationsystemspringboot.service.impl;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.exception.PurchaseException;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Purchase;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.User;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.FlightRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.PurchaseRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.repository.UserRepository;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.PurchaseService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class PurchaseServiceImpl implements PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;


    @Override
    public List<Purchase> getPurchaseOfUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("user not found"));

        return purchaseRepository.findByUser_UserId(userId);
    }

    @Override
    public Purchase purchaseFlight(Long userId, Long flightId, int quantity) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("user not found"));
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("flight not found"));
        if (flight.getAvailableSeats() < quantity) {
            throw new PurchaseException("not enough seats available");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - quantity);

        Purchase purchase = Purchase.builder()
                .purchaseNumber(UUID.randomUUID().toString())
                .purchaseTime(LocalDateTime.now())
                .pricePaid(flight.getPrice() * quantity)
                .quantity(quantity)
                .user(user)
                .flight(flight)
                .build();

        return purchaseRepository.save(purchase);
    }

    @Override
    public Purchase save(Purchase entity) {
        return null;
    }

    @Override
    public Optional<Purchase> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public List<Purchase> findAll() {
        return List.of();
    }

    @Override
    public Purchase update(Purchase entity, Long aLong) {
        return null;
    }
}
