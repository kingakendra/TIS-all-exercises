package com.example.product_catalog_extended.services;


import com.example.product_catalog_extended.DTOs.UserDTO;
import com.example.product_catalog_extended.DTOs.UserResponseDTO;
import com.example.product_catalog_extended.entities.User;
import com.example.product_catalog_extended.exceptions.UserNotFoundException;
import com.example.product_catalog_extended.mappers.UserMapper;
import com.example.product_catalog_extended.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    @Test
    void testGetAllUsers_ReturnsUserList() {

        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");

        when(userRepository.findAll()).thenReturn(List.of(user));


        List<UserResponseDTO> result = userService.getAllUsers();


        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("testuser", result.get(0).getUsername());
    }

    @Test
    void testGetUserById_ReturnsUser() {

        User user = new User();
        user.setId(1L);
        user.setUsername("testuser");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));


        UserResponseDTO result = userService.getUserById(1L);


        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("testuser", result.getUsername());
    }

    @Test
    void testGetUserById_UserNotFound() {

        when(userRepository.findById(1L)).thenReturn(Optional.empty());


        assertThrows(UserNotFoundException.class, () -> userService.getUserById(1L));
    }

    @Test
    void testAddUser_Success() {

        UserDTO dto = new UserDTO(null, "newuser");

        User userEntity = UserMapper.toEntity(dto);
        User savedUser = new User();
        savedUser.setId(5L);
        savedUser.setUsername("newuser");

        when(userRepository.save(any(User.class))).thenReturn(savedUser);


        UserResponseDTO result = userService.addUser(dto);


        assertNotNull(result);
        assertEquals(5L, result.getId());
        assertEquals("newuser", result.getUsername());
        verify(userRepository).save(any(User.class));
    }
}

