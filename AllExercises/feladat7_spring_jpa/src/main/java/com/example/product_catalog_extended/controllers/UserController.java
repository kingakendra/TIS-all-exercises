package com.example.product_catalog_extended.controllers;


import com.example.product_catalog_extended.DTOs.UserDTO;
import com.example.product_catalog_extended.DTOs.UserResponseDTO;
import com.example.product_catalog_extended.services.UserService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        log.info("Getting all users");
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        log.info("Getting user with id {}", id);
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> addUser(@Valid @RequestBody UserDTO userDto) {
        log.info("Adding user: {}", userDto);
        UserResponseDTO savedDto = userService.addUser(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }
}

