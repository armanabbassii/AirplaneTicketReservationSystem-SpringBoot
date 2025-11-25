package ir.maktabsharif.airplaneticketreservationsystemspringboot.repository;


import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    List<Purchase> findByUser_UserId(Long userUserId);
}
