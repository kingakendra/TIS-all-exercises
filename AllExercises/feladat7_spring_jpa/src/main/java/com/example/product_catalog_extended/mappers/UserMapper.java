package com.example.product_catalog_extended.mappers;

import com.example.product_catalog_extended.DTOs.UserDTO;
import com.example.product_catalog_extended.DTOs.UserResponseDTO;
import com.example.product_catalog_extended.entities.User;


public class UserMapper {


    public static User toEntity(UserDTO dto) {
        return new User(null, dto.getUsername());
    }

    public static UserResponseDTO toResponseDto(User entity) {
        return new UserResponseDTO(entity.getId(), entity.getUsername());
    }
}


