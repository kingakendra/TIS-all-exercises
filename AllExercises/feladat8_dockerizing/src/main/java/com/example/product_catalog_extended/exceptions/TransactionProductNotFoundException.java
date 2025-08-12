package com.example.product_catalog_extended.exceptions;

public class TransactionProductNotFoundException extends RuntimeException {
    public TransactionProductNotFoundException(Long transactionId, Long productId) {
        super("Product with id " + productId + " not found in transaction with id: " + transactionId);
    }
}
