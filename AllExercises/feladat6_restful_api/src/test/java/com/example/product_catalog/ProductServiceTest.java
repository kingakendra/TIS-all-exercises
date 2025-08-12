package com.example.product_catalog;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = new ProductRepository();
        productService = new ProductService(productRepository);
    }

    @Test
    void testAddAndRetrieveProduct() {
        ProductDTO dto = new ProductDTO("Laptop", 1000.0);
        ProductResponseDTO saved = productService.addProduct(dto);

        assertNotNull(saved.getId());
        assertEquals("Laptop", saved.getName());

        ProductResponseDTO found = productService.getProductById(saved.getId());
        assertNotNull(found);
        assertEquals(1000.0, found.getPrice());
    }

    @Test
    void testGetAllProducts() {
        productService.addProduct(new ProductDTO("Monitor", 160.0));
        productService.addProduct(new ProductDTO("Keyboard", 50.0));

        List<ProductResponseDTO> all = productService.getAllProducts();
        assertEquals(2, all.size());
    }

    @Test
    void testGetProductById_NotFound_ShouldThrowException() {
        long nonexistentId = 1000L;

        assertThrows(ProductNotFoundException.class, () -> {
            productService.getProductById(nonexistentId);
        });
    }
}

