package com.example.product_catalog_extended.DTOs;


import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
public class UserDTO {

    private Long id;

    @NotBlank(message = "Username must not be blank")
    private String username;


    public UserDTO(Long id, String username) {
        this.id = id;
        this.username = username;
    }
}
