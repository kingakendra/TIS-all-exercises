package com.example.product_catalog;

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

    public ProductDTO() {
    }

    public ProductDTO(String name, Double price) {

        this.name = name;
        this.price = price;
    }
}
