package com.example.product_catalog;

public class ProductMapper {
    public static ProductDTO toDto(Product product) {
        return new ProductDTO(

                product.getName(),
                product.getPrice()
        );
    }

    public static Product toEntity(ProductDTO dto) {
        return new Product(
                null,
                dto.getName(),
                dto.getPrice()
        );
    }

    public static ProductResponseDTO toResponseDto(Product product) {
        return new ProductResponseDTO(product.getId(), product.getName(), product.getPrice());
    }
}
