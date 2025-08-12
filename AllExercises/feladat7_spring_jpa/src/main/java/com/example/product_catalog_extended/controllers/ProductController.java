package com.example.product_catalog_extended.controllers;


import com.example.product_catalog_extended.DTOs.ProductDTO;
import com.example.product_catalog_extended.DTOs.ProductResponseDTO;
import com.example.product_catalog_extended.services.ProductService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping

    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        log.info("Getting all products");
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")

    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        log.info("Getting product with id {}", id);
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping

    public ResponseEntity<ProductResponseDTO> addProduct(@Valid @RequestBody ProductDTO productDto) {
        log.info("Adding product: {}", productDto);
        ProductResponseDTO savedDto = productService.addProduct(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);

    }
}

