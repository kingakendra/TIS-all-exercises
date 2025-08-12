package com.example.product_catalog;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ProductResponseDTO {
    private Long id;
    private String name;
    private Double price;

    public ProductResponseDTO() {
    }

    public ProductResponseDTO(Long id, String name, Double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
