package com.inventory.controller;

import com.inventory.dto.PurchaseDTOs;
import com.inventory.service.PurchaseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @PostMapping("/buy")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<?> buyProduct(@Valid @RequestBody PurchaseDTOs.PurchaseRequest request,
                                        Authentication authentication) {
        try {
            PurchaseDTOs.PurchaseResponse response =
                    purchaseService.buyProduct(request, authentication.getName());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/history")
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<List<PurchaseDTOs.PurchaseResponse>> getMyHistory(Authentication authentication) {
        return ResponseEntity.ok(purchaseService.getPurchaseHistory(authentication.getName()));
    }

    @GetMapping("/history/all")
    @PreAuthorize("hasAnyRole('OWNER','ADMIN')")
    public ResponseEntity<List<PurchaseDTOs.PurchaseResponse>> getAllHistory() {
        return ResponseEntity.ok(purchaseService.getAllPurchases());
    }
}
