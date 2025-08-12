package com.example.product_catalog_extended.services;


import com.example.product_catalog_extended.DTOs.ProductDTO;
import com.example.product_catalog_extended.DTOs.ProductResponseDTO;
import com.example.product_catalog_extended.entities.Product;
import com.example.product_catalog_extended.exceptions.ProductNotFoundException;
import com.example.product_catalog_extended.mappers.ProductMapper;
import com.example.product_catalog_extended.repositories.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);
    }

    @Test
    void testAddAndRetrieveProduct() {
        ProductDTO dto = new ProductDTO("Laptop", 1000.0, 5);

        Product productEntity = ProductMapper.toEntity(dto);
        Product savedEntity = new Product(1L, productEntity.getName(), productEntity.getPrice(), productEntity.getQuantity());


        when(productRepository.save(any(Product.class))).thenReturn(savedEntity);
        when(productRepository.findById(1L)).thenReturn(Optional.of(savedEntity));


        ProductResponseDTO savedDto = productService.addProduct(dto);

        assertNotNull(savedDto.getId());
        assertEquals("Laptop", savedDto.getName());


        ProductResponseDTO found = productService.getProductById(savedDto.getId());

        assertNotNull(found);
        assertEquals(1000.0, found.getPrice());
    }

    @Test
    void testGetAllProducts() {
        Product p1 = new Product(1L, "Monitor", 160.0, 10);
        Product p2 = new Product(2L, "Keyboard", 50.0, 20);

        when(productRepository.findAll()).thenReturn(List.of(p1, p2));

        List<ProductResponseDTO> all = productService.getAllProducts();

        assertEquals(2, all.size());
        assertEquals("Monitor", all.get(0).getName());
        assertEquals("Keyboard", all.get(1).getName());
    }

    @Test
    void testGetProductById_NotFound_ShouldThrowException() {
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> {
            productService.getProductById(999L);
        });
    }
}

