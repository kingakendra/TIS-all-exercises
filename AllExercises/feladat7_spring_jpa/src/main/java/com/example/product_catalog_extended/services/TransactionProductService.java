package com.example.product_catalog_extended.services;

import com.example.product_catalog_extended.entities.TransactionProduct;
import com.example.product_catalog_extended.entities.TransactionProductKey;
import com.example.product_catalog_extended.exceptions.TransactionProductNotFoundException;
import com.example.product_catalog_extended.repositories.TransactionProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionProductService {

    private final TransactionProductRepository transactionProductRepository;

    public TransactionProductService(TransactionProductRepository transactionProductRepository) {
        this.transactionProductRepository = transactionProductRepository;
    }

    public List<TransactionProduct> getAllTransactionProducts() {
        return transactionProductRepository.findAll();
    }

    public TransactionProduct getTransactionProductById(TransactionProductKey id) {
        return transactionProductRepository.findById(id)
                .orElseThrow(() ->
                        new TransactionProductNotFoundException(id.getTransactionId(), id.getProductId()));

    }

    public TransactionProduct saveTransactionProduct(TransactionProduct transactionProduct) {
        return transactionProductRepository.save(transactionProduct);
    }

    public void deleteTransactionProduct(TransactionProductKey id) {
        if (!transactionProductRepository.existsById(id)) {
            throw new TransactionProductNotFoundException(id.getTransactionId(), id.getProductId());
        }
        transactionProductRepository.deleteById(id);
    }
}

