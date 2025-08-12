package com.example.product_catalog_extended.DTOs;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProductResponseDTO {
    private Long id;
    private String name;
    private Double price;
    private int quantity;

    public ProductResponseDTO() {
    }

    public ProductResponseDTO(Long id, String name, Double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
