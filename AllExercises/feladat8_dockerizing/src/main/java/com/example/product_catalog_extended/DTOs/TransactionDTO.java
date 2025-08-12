package com.example.product_catalog_extended.DTOs;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotNull;

import java.util.List;

@Getter
@Setter
public class TransactionDTO {

    @NotNull(message = "User ID must not be null")
    private Long userId;
    @NotEmpty(message = "Transaction must have at least one item")
    private List<@Valid TransactionProductDTO> items;

    public TransactionDTO() {
    }

    public TransactionDTO(Long userId, List<TransactionProductDTO> items) {
        this.userId = userId;
        this.items = items;
    }
}


