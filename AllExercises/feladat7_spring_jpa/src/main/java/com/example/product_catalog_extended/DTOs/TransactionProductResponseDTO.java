package com.example.product_catalog_extended.DTOs;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransactionProductResponseDTO {

    private Long productId;
    @JsonProperty("name")
    private String productName;
    private Double price;
    private int quantity;

    public TransactionProductResponseDTO() {
    }

    public TransactionProductResponseDTO(Long productId, String productName, Double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
}
