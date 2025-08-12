package com.example.product_catalog_extended.services;

import com.example.product_catalog_extended.DTOs.ProductDTO;
import com.example.product_catalog_extended.DTOs.ProductResponseDTO;
import com.example.product_catalog_extended.exceptions.ProductNotFoundException;
import com.example.product_catalog_extended.entities.Product;
import com.example.product_catalog_extended.mappers.ProductMapper;
import com.example.product_catalog_extended.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toResponseDto)
                .toList();
    }


    public ProductResponseDTO getProductById(Long id) {
        Product entity = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductMapper.toResponseDto(entity);
    }


    public ProductResponseDTO addProduct(ProductDTO dto) {
        Product entity = ProductMapper.toEntity(dto);
        Product saved = productRepository.save(entity);
        return ProductMapper.toResponseDto(saved);
    }
}

