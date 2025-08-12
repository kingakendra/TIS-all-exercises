package com.example.product_catalog_extended.controllers;


import com.example.product_catalog_extended.DTOs.UserDTO;
import com.example.product_catalog_extended.DTOs.UserResponseDTO;
import com.example.product_catalog_extended.services.UserService;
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

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("GET /api/users should return list of users")
    void testGetAllUsers() throws Exception {
        Mockito.when(userService.getAllUsers())
                .thenReturn(List.of(
                        new UserResponseDTO(1L, "Ana"),
                        new UserResponseDTO(2L, "John")
                ));

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].username", is("Ana")))
                .andExpect(jsonPath("$[1].username", is("John")));
    }

    @Test
    @DisplayName("GET /api/users/{id} should return a user")
    void testGetUserById() throws Exception {
        Long id = 1L;
        Mockito.when(userService.getUserById(id))
                .thenReturn(new UserResponseDTO(id, "Ana"));

        mockMvc.perform(get("/api/users/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username", is("Ana")));
    }

    @Test
    @DisplayName("GET /api/users/{id} should return 404 when user not found")
    void testGetUserById_NotFound() throws Exception {
        Long nonExistingId = 99L;

        Mockito.when(userService.getUserById(nonExistingId))
                .thenThrow(new com.example.product_catalog_extended.exceptions.UserNotFoundException(nonExistingId));

        mockMvc.perform(get("/api/users/{id}", nonExistingId))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/users should return empty list when no users exist")
    void testGetAllUsers_Empty() throws Exception {
        Mockito.when(userService.getAllUsers())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    @DisplayName("POST /api/users should add new user")
    void testAddUser() throws Exception {
        UserDTO inputDto = new UserDTO(null, "Charlie");
        UserResponseDTO returnedDto = new UserResponseDTO(3L, "Charlie");

        Mockito.when(userService.addUser(Mockito.any(UserDTO.class)))
                .thenReturn(returnedDto);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(inputDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username", is("Charlie")));
    }

    @Test
    @DisplayName("POST /api/users - invalid data should return 400")
    void testAddUser_Invalid() throws Exception {
        UserDTO invalidDto = new UserDTO(null, "");

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDto)))
                .andExpect(status().isBadRequest());
    }
}

