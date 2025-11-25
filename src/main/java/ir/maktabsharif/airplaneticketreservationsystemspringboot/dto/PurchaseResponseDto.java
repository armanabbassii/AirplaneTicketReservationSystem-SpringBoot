package ir.maktabsharif.airplaneticketreservationsystemspringboot.dto;

import java.time.LocalDateTime;

public record PurchaseResponseDto(
        Long purchaseId,
        String purchaseNumber,
        Long userId,
        Long flightId,
        Double pricePaid,
        Integer quantity,
        LocalDateTime purchaseTime
) {
}
