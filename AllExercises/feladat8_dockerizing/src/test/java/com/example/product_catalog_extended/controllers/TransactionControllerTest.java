package com.example.product_catalog_extended.controllers;

import com.example.product_catalog_extended.DTOs.TransactionDTO;
import com.example.product_catalog_extended.DTOs.TransactionProductDTO;
import com.example.product_catalog_extended.DTOs.TransactionResponseDTO;
import com.example.product_catalog_extended.DTOs.TransactionProductResponseDTO;
import com.example.product_catalog_extended.exceptions.TransactionNotFoundException;
import com.example.product_catalog_extended.services.TransactionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TransactionService transactionService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("GET /api/transactions - should return all transactions")
    void testGetAllTransactions() throws Exception {
        LocalDateTime timestamp = LocalDateTime.now();

        TransactionProductResponseDTO productDto1 = new TransactionProductResponseDTO(10L, "Tablet", 124.00,2);
        TransactionProductResponseDTO productDto2 = new TransactionProductResponseDTO(20L, "Phone", 222.50,1);

        TransactionResponseDTO dto1 = new TransactionResponseDTO(1L, 1L, timestamp, List.of(productDto1));
        TransactionResponseDTO dto2 = new TransactionResponseDTO(2L, 2L, timestamp, List.of(productDto2));

        Mockito.when(transactionService.getAllTransactions())
                .thenReturn(List.of(dto1, dto2));

        mockMvc.perform(get("/api/transactions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(dto1.getId()))
                .andExpect(jsonPath("$[0].userId").value(dto1.getUserId()))
                .andExpect(jsonPath("$[0].items[0].productId").value(10L))
                .andExpect(jsonPath("$[0].items[0].name").value("Tablet"))
                .andExpect(jsonPath("$[0].items[0].price").value(124.00))
                .andExpect(jsonPath("$[1].id").value(dto2.getId()))
                .andExpect(jsonPath("$[1].items[0].name").value("Phone"));
    }

    @Test
    @DisplayName("GET /api/transactions/user/{userId} - should return user transactions")
    void testGetTransactionsByUser() throws Exception {
        Long userId = 1L;
        LocalDateTime timestamp = LocalDateTime.now();

        TransactionProductResponseDTO productDto = new TransactionProductResponseDTO(10L, "Tablet", 124.00,2);

        TransactionResponseDTO dto = new TransactionResponseDTO(3L, userId, timestamp, List.of(productDto));

        Mockito.when(transactionService.getTransactionsByUser(userId))
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/api/transactions/user/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1))
                .andExpect(jsonPath("$[0].userId").value(userId))
                .andExpect(jsonPath("$[0].items[0].name").value("Tablet"));
    }
    @Test
    @DisplayName("GET /api/transactions/user/{userId} - should return empty list if user has no transactions")
    void testGetTransactionsByUser_Empty() throws Exception {
        Long userId = 1L;

        Mockito.when(transactionService.getTransactionsByUser(userId))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/transactions/user/{userId}", userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(0));
    }

    @Test
    @DisplayName("POST /api/transactions - should create new transaction")
    void testAddTransaction() throws Exception {
        TransactionProductDTO item1 = new TransactionProductDTO(10L, 2);
        TransactionProductDTO item2 = new TransactionProductDTO(20L, 1);

        TransactionDTO requestDto = new TransactionDTO(1L, List.of(item1, item2));
        TransactionProductResponseDTO productDto = new TransactionProductResponseDTO(10L, "Tablet", 124.00,2);

        TransactionResponseDTO responseDto = new TransactionResponseDTO(
                5L,
                1L,
                LocalDateTime.now(),
                List.of(productDto)
        );

        Mockito.when(transactionService.addTransaction(Mockito.any(TransactionDTO.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/api/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(responseDto.getId()))
                .andExpect(jsonPath("$.userId").value(responseDto.getUserId()))
                .andExpect(jsonPath("$.items[0].productId").value(10L))
                .andExpect(jsonPath("$.items[0].name").value("Tablet"))
                .andExpect(jsonPath("$.items[0].price").value(124.00));
    }
    @Test
    @DisplayName("POST /api/transactions - invalid data should return 400")
    void testAddTransaction_Invalid() throws Exception {

        TransactionDTO invalidRequest = new TransactionDTO(null, List.of());

        mockMvc.perform(post("/api/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("DELETE /api/transactions/{id} - should delete transaction")
    void testDeleteTransaction() throws Exception {
        Long transactionId = 99L;

        mockMvc.perform(delete("/api/transactions/{id}", transactionId))
                .andExpect(status().isNoContent());

        Mockito.verify(transactionService).deleteTransactionById(transactionId);
    }
    @Test
    @DisplayName("DELETE /api/transactions/{id} - should return 404 when transaction not found")
    void testDeleteTransaction_NotFound() throws Exception {
        Long nonExistingId = 999L;

        Mockito.doThrow(new TransactionNotFoundException(nonExistingId))
                .when(transactionService).deleteTransactionById(nonExistingId);

        mockMvc.perform(delete("/api/transactions/{id}", nonExistingId))
                .andExpect(status().isNotFound());
    }

}
