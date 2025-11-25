package ir.maktabsharif.airplaneticketreservationsystemspringboot.controller.purchase;


import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.FlightResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.PurchaseRequestDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.dto.PurchaseResponseDto;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.mapper.PurchaseMapper;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Flight;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.model.Purchase;
import ir.maktabsharif.airplaneticketreservationsystemspringboot.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseController {
    private final PurchaseService purchaseService;
    private final PurchaseMapper purchaseMapper;

    @PostMapping
    public ResponseEntity<PurchaseResponseDto> purchaseFlight(
            @RequestBody PurchaseRequestDto dto
    ) {
        Purchase purchase = purchaseService.purchaseFlight(
                dto.userId(), dto.flightId(), dto.quantity()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(purchaseMapper.toDto(purchase));
    }

    @GetMapping("/users/{userId}/purchases")
    public ResponseEntity<List<PurchaseResponseDto>> getUserPurchases(
            @PathVariable Long userId
    ) {
        List<Purchase> purchases = purchaseService.getPurchaseOfUser(userId);
        return ResponseEntity.ok(
                purchases.stream()
                        .map(purchaseMapper::toDto)
                        .toList()
        );
    }

}
