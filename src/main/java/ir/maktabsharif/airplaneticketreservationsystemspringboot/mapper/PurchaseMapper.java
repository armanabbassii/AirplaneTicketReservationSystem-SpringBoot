package ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper;

import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.PurchaseResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.UserResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Purchase;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.User;
import org.springframework.stereotype.Component;

@Component
public class PurchaseMapper {
    public PurchaseResponseDto toDto(Purchase purchase) {
        return new PurchaseResponseDto(
                purchase.getPurchaseId(),
                purchase.getPurchaseNumber(),
                purchase.getUser().getUserId(),
                purchase.getFlight().getFlightId(),
                purchase.getPricePaid(),
                purchase.getQuantity(),
                purchase.getPurchaseTime()
        );
    }
}
