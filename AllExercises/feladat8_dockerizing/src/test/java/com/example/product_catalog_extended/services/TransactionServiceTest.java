package com.example.product_catalog_extended.services;


import com.example.product_catalog_extended.DTOs.TransactionDTO;
import com.example.product_catalog_extended.DTOs.TransactionProductDTO;
import com.example.product_catalog_extended.DTOs.TransactionResponseDTO;
import com.example.product_catalog_extended.entities.Product;
import com.example.product_catalog_extended.entities.Transaction;
import com.example.product_catalog_extended.entities.User;
import com.example.product_catalog_extended.exceptions.ProductNotFoundException;
import com.example.product_catalog_extended.exceptions.UserNotFoundException;
import com.example.product_catalog_extended.repositories.ProductRepository;
import com.example.product_catalog_extended.repositories.TransactionRepository;
import com.example.product_catalog_extended.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TransactionServiceTest {

    private TransactionRepository transactionRepository;
    private UserRepository userRepository;
    private ProductRepository productRepository;
    private TransactionService transactionService;

    @BeforeEach
    void setUp() {
        transactionRepository = mock(TransactionRepository.class);
        userRepository = mock(UserRepository.class);
        productRepository = mock(ProductRepository.class);
        transactionService = new TransactionService(transactionRepository, userRepository, productRepository);
    }

    @Test
    void testAddTransaction_Success() {

        TransactionProductDTO itemDto = new TransactionProductDTO(1L, 2);
        TransactionDTO dto = new TransactionDTO(1L, List.of(itemDto));

        User user = new User();
        user.setId(1L);

        Product product = new Product();
        product.setId(1L);
        product.setQuantity(10);
        product.setPrice(100.0);
        product.setName("TestProduct");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        ArgumentCaptor<Product> productCaptor = ArgumentCaptor.forClass(Product.class);
        ArgumentCaptor<Transaction> transactionCaptor = ArgumentCaptor.forClass(Transaction.class);

        when(transactionRepository.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));
        when(productRepository.save(any(Product.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TransactionResponseDTO response = transactionService.addTransaction(dto);

        verify(productRepository).save(productCaptor.capture());
        Product savedProduct = productCaptor.getValue();
        assertEquals(8, savedProduct.getQuantity());


        verify(transactionRepository, times(2)).save(transactionCaptor.capture());


        List<Transaction> savedTransactions = transactionCaptor.getAllValues();


        Transaction savedTransaction = savedTransactions.get(savedTransactions.size() - 1);

        assertEquals(user, savedTransaction.getUser());
        assertEquals(1, savedTransaction.getItems().size());
        assertEquals(product, savedTransaction.getItems().get(0).getProduct());
        assertEquals(2, savedTransaction.getItems().get(0).getQuantity());

        assertNotNull(response);
        assertEquals(1L, response.getUserId());
    }


    @Test
    void testAddTransaction_UserNotFound() {
        TransactionDTO dto = new TransactionDTO(1L, List.of());

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> transactionService.addTransaction(dto));
    }

    @Test
    void testAddTransaction_ProductNotFound() {
        TransactionProductDTO itemDto = new TransactionProductDTO(1L, 2);
        TransactionDTO dto = new TransactionDTO(1L, List.of(itemDto));

        User user = new User();
        user.setId(1L);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(productRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> transactionService.addTransaction(dto));
    }

    @Test
    void testAddTransaction_InsufficientProductQuantity() {
        TransactionProductDTO itemDto = new TransactionProductDTO(1L, 20);
        TransactionDTO dto = new TransactionDTO(1L, List.of(itemDto));

        User user = new User();
        user.setId(1L);

        Product product = new Product();
        product.setId(1L);
        product.setQuantity(10);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        assertThrows(IllegalArgumentException.class, () -> transactionService.addTransaction(dto));
    }
}

