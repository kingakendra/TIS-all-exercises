package com.example.product_catalog_extended.services;

import com.example.product_catalog_extended.DTOs.UserDTO;
import com.example.product_catalog_extended.DTOs.UserResponseDTO;
import com.example.product_catalog_extended.entities.User;
import com.example.product_catalog_extended.exceptions.UserNotFoundException;
import com.example.product_catalog_extended.mappers.UserMapper;
import com.example.product_catalog_extended.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public UserResponseDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return UserMapper.toResponseDto(user);
    }

    public UserResponseDTO addUser(UserDTO dto) {
        User user = UserMapper.toEntity(dto);
        User saved = userRepository.save(user);
        return UserMapper.toResponseDto(saved);
    }
}
