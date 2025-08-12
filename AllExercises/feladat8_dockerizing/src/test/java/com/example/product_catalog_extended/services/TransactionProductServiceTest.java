package com.example.product_catalog_extended.services;


import com.example.product_catalog_extended.entities.TransactionProduct;
import com.example.product_catalog_extended.entities.TransactionProductKey;
import com.example.product_catalog_extended.exceptions.TransactionProductNotFoundException;
import com.example.product_catalog_extended.repositories.TransactionProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransactionProductServiceTest {

    private TransactionProductRepository transactionProductRepository;
    private TransactionProductService transactionProductService;

    @BeforeEach
    void setUp() {
        transactionProductRepository = mock(TransactionProductRepository.class);
        transactionProductService = new TransactionProductService(transactionProductRepository);
    }

    @Test
    void testGetAllTransactionProducts_ReturnsList() {

        TransactionProduct product = new TransactionProduct();
        when(transactionProductRepository.findAll()).thenReturn(List.of(product));


        List<TransactionProduct> result = transactionProductService.getAllTransactionProducts();


        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void testGetTransactionProductById_Found() {

        TransactionProductKey id = new TransactionProductKey(1L, 2L);
        TransactionProduct product = new TransactionProduct();
        product.setId(id);

        when(transactionProductRepository.findById(id)).thenReturn(Optional.of(product));


        TransactionProduct result = transactionProductService.getTransactionProductById(id);


        assertNotNull(result);
        assertEquals(id, result.getId());
    }

    @Test
    void testGetTransactionProductById_NotFound() {

        TransactionProductKey id = new TransactionProductKey(1L, 2L);
        when(transactionProductRepository.findById(id)).thenReturn(Optional.empty());


        assertThrows(TransactionProductNotFoundException.class,
                () -> transactionProductService.getTransactionProductById(id));
    }

    @Test
    void testSaveTransactionProduct_Success() {

        TransactionProduct product = new TransactionProduct();
        when(transactionProductRepository.save(product)).thenReturn(product);


        TransactionProduct saved = transactionProductService.saveTransactionProduct(product);


        assertNotNull(saved);
        verify(transactionProductRepository).save(product);
    }

    @Test
    void testDeleteTransactionProduct_Success() {

        TransactionProductKey id = new TransactionProductKey(1L, 2L);
        when(transactionProductRepository.existsById(id)).thenReturn(true);


        transactionProductService.deleteTransactionProduct(id);


        verify(transactionProductRepository).deleteById(id);
    }

    @Test
    void testDeleteTransactionProduct_NotFound() {

        TransactionProductKey id = new TransactionProductKey(1L, 2L);
        when(transactionProductRepository.existsById(id)).thenReturn(false);


        assertThrows(TransactionProductNotFoundException.class,
                () -> transactionProductService.deleteTransactionProduct(id));
    }
}

