package com.example.product_catalog_extended.mappers;

import com.example.product_catalog_extended.DTOs.TransactionDTO;
import com.example.product_catalog_extended.DTOs.TransactionProductResponseDTO;
import com.example.product_catalog_extended.DTOs.TransactionResponseDTO;
import com.example.product_catalog_extended.entities.Transaction;
import com.example.product_catalog_extended.entities.TransactionProduct;
import com.example.product_catalog_extended.entities.User;

import java.time.LocalDateTime;
import java.util.List;

public class TransactionMapper {

    public static Transaction toEntity(TransactionDTO dto, User user, List<TransactionProduct> items) {
        Transaction entity = new Transaction();
        entity.setUser(user);
        entity.setItems(items);
        entity.setTimestamp(LocalDateTime.now());
        return entity;
    }

    public static TransactionResponseDTO toResponseDto(Transaction entity) {
        List<TransactionProductResponseDTO> items = entity.getItems()
                .stream()
                .map(TransactionProductMapper::toResponseDto)
                .toList();

        return new TransactionResponseDTO(
                entity.getId(),
                entity.getUser().getId(),
                entity.getTimestamp(),
                items
        );
    }
}
