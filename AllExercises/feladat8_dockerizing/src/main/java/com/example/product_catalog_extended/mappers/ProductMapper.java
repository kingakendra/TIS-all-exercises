package com.example.product_catalog_extended.mappers;


import com.example.product_catalog_extended.DTOs.ProductDTO;
import com.example.product_catalog_extended.DTOs.ProductResponseDTO;
import com.example.product_catalog_extended.entities.Product;

import java.util.ArrayList;

public class ProductMapper {
    public static ProductDTO toDto(Product product) {
        return new ProductDTO(

                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    public static Product toEntity(ProductDTO dto) {
        return new Product(
                null,
                dto.getName(),
                dto.getPrice(),
                dto.getQuantity(),
                new ArrayList<>()
        );
    }

    public static ProductResponseDTO toResponseDto(Product product) {
        return new ProductResponseDTO(product.getId(), product.getName(), product.getPrice(), product.getQuantity());
    }
}

