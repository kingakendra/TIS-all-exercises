package com.example.product_catalog_extended.controllers;

import com.example.product_catalog_extended.DTOs.ProductDTO;
import com.example.product_catalog_extended.DTOs.ProductResponseDTO;
import com.example.product_catalog_extended.services.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("GET /api/products should return list of products")
    void testGetAllProducts() throws Exception {

        Mockito.when(productService.getAllProducts())
                .thenReturn(List.of(
                        new ProductResponseDTO(1L,"Monitor", 160.0, 20),
                        new ProductResponseDTO(2L,"Keyboard", 50.0, 50)
                ));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Monitor")))
                .andExpect(jsonPath("$[1].name", is("Keyboard")));
    }
    @Test
    @DisplayName("GET /api/products should return empty list when no products exist")
    void testGetAllProducts_EmptyList() throws Exception {


        Mockito.when(productService.getAllProducts())
                .thenReturn(List.of());


        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("GET /api/products/{id} should return a product")
    void testGetProductById() throws Exception {
        Long id = 1L;

        Mockito.when(productService.getProductById(id))
                .thenReturn(new ProductResponseDTO(id,"Laptop", 1200.0, 10));

        mockMvc.perform(get("/api/products/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Laptop")))
                .andExpect(jsonPath("$.price", is(1200.0)));
    }
    @Test
    @DisplayName("GET /api/products/{id} should return 404 when product not found")
    void testGetProductById_NotFound() throws Exception {
        Long nonExistentId = 99L;


        Mockito.when(productService.getProductById(nonExistentId))
                .thenThrow(new com.example.product_catalog_extended.exceptions.ProductNotFoundException(nonExistentId));

        mockMvc.perform(get("/api/products/{id}", nonExistentId))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/products should add new product")
    void testAddProduct() throws Exception {
        ProductDTO inputDto = new ProductDTO("Tablet", 300.0, 5);
        ProductResponseDTO returnedDto = new ProductResponseDTO(3L,"Tablet", 300.0, 5);

        Mockito.when(productService.addProduct(Mockito.any(ProductDTO.class)))
                .thenReturn(returnedDto);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name", is("Tablet")))
                .andExpect(jsonPath("$.price", is(300.0)));
    }

    @Test
    @DisplayName("POST /api/products - invalid data should return 400")
    void testAddProduct_Invalid() throws Exception {
        ProductDTO dto = new ProductDTO("", 0.0, 0);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());

    }
}
