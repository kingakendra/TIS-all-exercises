package com.example.product_catalog_extended.services;

import com.example.product_catalog_extended.DTOs.TransactionDTO;
import com.example.product_catalog_extended.DTOs.TransactionResponseDTO;
import com.example.product_catalog_extended.entities.Product;
import com.example.product_catalog_extended.entities.Transaction;
import com.example.product_catalog_extended.entities.TransactionProduct;
import com.example.product_catalog_extended.entities.User;
import com.example.product_catalog_extended.exceptions.ProductNotFoundException;
import com.example.product_catalog_extended.exceptions.TransactionNotFoundException;
import com.example.product_catalog_extended.exceptions.TransactionProductNotFoundException;
import com.example.product_catalog_extended.exceptions.UserNotFoundException;
import com.example.product_catalog_extended.mappers.TransactionMapper;
import com.example.product_catalog_extended.mappers.TransactionProductMapper;
import com.example.product_catalog_extended.repositories.ProductRepository;
import com.example.product_catalog_extended.repositories.TransactionRepository;
import com.example.product_catalog_extended.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              UserRepository userRepository,
                              ProductRepository productRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public TransactionResponseDTO addTransaction(TransactionDTO dto) {
        Long userId = dto.getUserId();
        return createTransaction(userId, dto);
    }

    public List<TransactionResponseDTO> getAllTransactions() {
        return transactionRepository.findAll().stream()
                .map(TransactionMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<TransactionResponseDTO> getTransactionsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        return transactionRepository.findByUser(user).stream()
                .map(TransactionMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TransactionResponseDTO createTransaction(Long userId, TransactionDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        Transaction transaction = TransactionMapper.toEntity(dto, user, new ArrayList<>());
        Transaction savedTransaction = transactionRepository.save(transaction);

        List<TransactionProduct> items = dto.getItems().stream()
                .map(itemDto -> {
                    Product product = productRepository.findById(itemDto.getProductId())
                            .orElseThrow(() -> new ProductNotFoundException(itemDto.getProductId()));

                    if (product.getQuantity() < itemDto.getQuantity()) {
                        throw new IllegalArgumentException("Insufficient product quantity for product id: " + product.getId());
                    }

                    product.setQuantity(product.getQuantity() - itemDto.getQuantity());
                    productRepository.save(product);

                    return TransactionProductMapper.toEntity(itemDto, savedTransaction, product);
                })
                .collect(Collectors.toList());

        savedTransaction.setItems(items);

        Transaction savedFinal = transactionRepository.save(savedTransaction);
        return TransactionMapper.toResponseDto(savedFinal);
    }

    @Transactional
    public void deleteTransactionById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new TransactionNotFoundException(id));


        for (TransactionProduct item : transaction.getItems()) {
            Product product = item.getProduct();
            product.setQuantity(product.getQuantity() + item.getQuantity());
            productRepository.save(product);
        }

        transactionRepository.deleteById(id);
    }

    @Transactional
    public void addProductToTransaction(Long productId, Long transactionId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));

        if (product.getQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient product quantity");
        }

        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(transactionId));


        TransactionProduct existingItem = transaction.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
        } else {
            TransactionProduct newItem = new TransactionProduct();
            newItem.setProduct(product);
            newItem.setTransaction(transaction);
            newItem.setQuantity(quantity);

            transaction.getItems().add(newItem);
        }

        product.setQuantity(product.getQuantity() - quantity);
        productRepository.save(product);
        transactionRepository.save(transaction);
    }

    @Transactional
    public void removeProductFromTransaction(Long transactionId, Long productId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new TransactionNotFoundException(transactionId));

        TransactionProduct itemToRemove = transaction.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new TransactionProductNotFoundException(transactionId, productId));

        Product product = itemToRemove.getProduct();
        product.setQuantity(product.getQuantity() + itemToRemove.getQuantity());
        productRepository.save(product);

        transaction.getItems().remove(itemToRemove);

        transactionRepository.save(transaction);
    }
}




