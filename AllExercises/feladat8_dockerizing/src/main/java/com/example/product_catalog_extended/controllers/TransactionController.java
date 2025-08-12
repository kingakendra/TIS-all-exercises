package com.example.product_catalog_extended.controllers;

import com.example.product_catalog_extended.DTOs.TransactionDTO;
import com.example.product_catalog_extended.DTOs.TransactionResponseDTO;
import com.example.product_catalog_extended.services.TransactionService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;
    private static final Logger log = LoggerFactory.getLogger(TransactionController.class);

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<List<TransactionResponseDTO>> getAllTransactions() {
        log.info("Getting all transactions");
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TransactionResponseDTO>> getTransactionsByUser(@PathVariable Long userId) {
        log.info("Getting transactions for user with id {}", userId);
        return ResponseEntity.ok(transactionService.getTransactionsByUser(userId));
    }

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> addTransaction(@Valid @RequestBody TransactionDTO transactionDto) {
        log.info("Adding transaction: {}", transactionDto);
        TransactionResponseDTO savedDto = transactionService.addTransaction(transactionDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
    }

    @PutMapping("/{transactionId}/products/{productId}")
    public ResponseEntity<Void> addProductToTransaction(
            @PathVariable Long transactionId,
            @PathVariable Long productId,
            @RequestParam int quantity) {

        transactionService.addProductToTransaction(productId, transactionId, quantity);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        log.info("Deleting transaction with id {}", id);
        transactionService.deleteTransactionById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{transactionId}/products/{productId}")
    public ResponseEntity<Void> removeProductFromTransaction(
            @PathVariable Long transactionId,
            @PathVariable Long productId) {
        log.info("Removing product {} from transaction {}", productId, transactionId);
        transactionService.removeProductFromTransaction(transactionId, productId);
        return ResponseEntity.noContent().build();
    }

}
