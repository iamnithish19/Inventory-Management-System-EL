package com.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;

public class PurchaseDTOs {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PurchaseRequest {
        @NotNull(message = "Product ID is required")
        private Long productId;

        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be positive")
        private Integer quantity;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PurchaseResponse {
        private Long id;
        private Long productId;
        private String productName;
        private String category;
        private int quantity;
        private double pricePerUnit;
        private double totalPrice;
        private String purchasedAt;
        private String username;
        // Bill details
        private String billMessage;
    }
}
