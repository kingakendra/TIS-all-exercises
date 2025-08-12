package com.example.product_catalog_extended.DTOs;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class TransactionResponseDTO {

    private Long id;
    private Long userId;
    private LocalDateTime timestamp;
    private List<TransactionProductResponseDTO> items;

    public TransactionResponseDTO() {
    }

    public TransactionResponseDTO(Long id, Long userId, LocalDateTime timestamp, List<TransactionProductResponseDTO> items) {
        this.id = id;
        this.userId = userId;
        this.timestamp = timestamp;
        this.items = items;
    }
}

