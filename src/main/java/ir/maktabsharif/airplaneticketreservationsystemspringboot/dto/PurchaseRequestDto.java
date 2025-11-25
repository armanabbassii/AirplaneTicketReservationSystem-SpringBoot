package ir.maktabsharif.airplaneticketreservationsystemspringboot.dto;

public record PurchaseRequestDto(
        Long userId,
        Long flightId,
        int quantity
) {
}
