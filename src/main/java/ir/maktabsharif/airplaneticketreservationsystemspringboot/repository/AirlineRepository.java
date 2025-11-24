package ir.maktabsharif.airplaneticketreservationsystemspringboot.repository;


import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AirlineRepository extends JpaRepository<AirlineCompany, Long> {
    Optional<AirlineCompany> findByUsername(String username);
}
