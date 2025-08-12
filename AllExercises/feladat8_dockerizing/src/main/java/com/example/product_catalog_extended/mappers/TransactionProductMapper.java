package com.example.product_catalog_extended.mappers;

import com.example.product_catalog_extended.DTOs.TransactionProductDTO;
import com.example.product_catalog_extended.DTOs.TransactionProductResponseDTO;
import com.example.product_catalog_extended.entities.Product;
import com.example.product_catalog_extended.entities.Transaction;
import com.example.product_catalog_extended.entities.TransactionProduct;
import com.example.product_catalog_extended.entities.TransactionProductKey;

public class TransactionProductMapper {

    public static TransactionProduct toEntity(TransactionProductDTO dto, Transaction transaction, Product product) {
        TransactionProduct entity = new TransactionProduct();
        TransactionProductKey key = new TransactionProductKey();
        key.setTransactionId(transaction.getId());
        key.setProductId(product.getId());
        entity.setId(key);
        entity.setTransaction(transaction);
        entity.setProduct(product);
        entity.setQuantity(dto.getQuantity());
        return entity;
    }

    public static TransactionProductResponseDTO toResponseDto(TransactionProduct entity) {
        return new TransactionProductResponseDTO(
                entity.getProduct().getId(),
                entity.getProduct().getName(),
                entity.getProduct().getPrice(),
                entity.getQuantity()
        );
    }
}

