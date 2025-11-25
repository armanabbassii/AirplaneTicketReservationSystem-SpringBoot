package ir.maktabsharif.airplaneticketreservationsystemspringboot.service;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.AirlineCompany;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Purchase;

import java.util.List;

public interface PurchaseService extends BaseService<Purchase, Long> {
    Purchase purchaseFlight(Long userId, Long flightId, int quantity);
    List<Purchase> getPurchaseOfUser(Long userId);

}
