package org.example.service;

import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(String productId);
}
