package com.example.product_catalog_extended.DTOs;

import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionProductDTO {

    @Positive(message = "Product ID must be greater than zero")
    private Long productId;

    @Positive(message = "Quantity must be greater than zero")
    private int quantity;

    public TransactionProductDTO() {
    }

    public TransactionProductDTO(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
}

