package com.example.product_catalog;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("GET /api/products - should return list of products")
    void testGetAllProducts() throws Exception {
        List<ProductResponseDTO> dtos = List.of(
                new ProductResponseDTO(1L, "Monitor", 160.0),
                new ProductResponseDTO(2L, "Keyboard", 50.0)
        );

        Mockito.when(productService.getAllProducts()).thenReturn(dtos);


        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(dtos.size()))
                .andExpect(jsonPath("$[0].id").value(dtos.get(0).getId()))
                .andExpect(jsonPath("$[0].name").value(dtos.get(0).getName()))
                .andExpect(jsonPath("$[0].price").value(dtos.get(0).getPrice()))
                .andExpect(jsonPath("$[1].id").value(dtos.get(1).getId()))
                .andExpect(jsonPath("$[1].name").value(dtos.get(1).getName()))
                .andExpect(jsonPath("$[1].price").value(dtos.get(1).getPrice()));
    }

    @Test
    @DisplayName("GET /api/products - should return empty list when no products exist")
    void testGetAllProducts_EmptyList() throws Exception {
        Mockito.when(productService.getAllProducts()).thenReturn(List.of());
        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(0));
    }


    @Test
    @DisplayName("GET /api/products/{id} - should return a product by ID")
    void testGetProductById() throws Exception {
        ProductResponseDTO dto = new ProductResponseDTO(1L, "Laptop", 1500.0);
        Mockito.when(productService.getProductById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(dto.getId()))
                .andExpect(jsonPath("$.name").value(dto.getName()))
                .andExpect(jsonPath("$.price").value(dto.getPrice()));
    }

    @Test
    @DisplayName("GET /api/products/{id} - should return 404 when product not found")
    void testGetProductById_NotFound() throws Exception {
        Long nonexistentId = 999L;

        Mockito.when(productService.getProductById(nonexistentId))
                .thenThrow(new ProductNotFoundException(nonexistentId));

        mockMvc.perform(get("/api/products/" + nonexistentId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message")
                        .value("Product not found with id: " + nonexistentId));
    }

    @Test
    @DisplayName("POST /api/products - should add and return product")
    void testAddProduct() throws Exception {

        ProductDTO dtoRequest = new ProductDTO("Tablet", 300.0);
        ProductResponseDTO dtoResponse = new ProductResponseDTO(1L, "Tablet", 300.0);

        Mockito.when(productService.addProduct(any(ProductDTO.class)))
                .thenReturn(dtoResponse);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dtoRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(dtoResponse.getId()))
                .andExpect(jsonPath("$.name").value(dtoResponse.getName()))
                .andExpect(jsonPath("$.price").value(dtoResponse.getPrice()));


    }

    @Test
    @DisplayName("POST /api/products - missing name should return 400 Bad Request with error message")
    void testAddProduct_ValidationFail() throws Exception {
        ProductDTO invalidDto = new ProductDTO("", 300.0);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.name").exists())
                .andExpect(jsonPath("$.name").value("Product name must not be blank"));
    }

    @Test
    @DisplayName("POST /api/products - price zero or negative should return 400 Bad Request")
    void testAddProduct_InvalidPrice() throws Exception {
        ProductDTO invalidDto = new ProductDTO("ValidName", 0.0);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.price").exists())
                .andExpect(jsonPath("$.price").value("Price must be greater than zero"));
    }
}

