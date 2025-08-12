package com.example.product_catalog_extended.DTOs;


import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;


@Getter
@Setter
public class ProductDTO {

    @NotBlank(message = "Product name must not be blank")
    private String name;

    @Positive(message = "Price must be greater than zero")
    private Double price;

    @Positive(message = "Quantity must be greater than zero")
    private int quantity;


    public ProductDTO(String name, Double price, Integer quantity) {

        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

