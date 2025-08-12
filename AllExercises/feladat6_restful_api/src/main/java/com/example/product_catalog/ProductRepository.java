package com.example.product_catalog;

import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class ProductRepository {
    private final Map<Long, Product> productStore = new HashMap<>();
    private long currentId = 1;

    public List<Product> findAll() {
        return new ArrayList<>(productStore.values());
    }

    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(productStore.get(id));
    }

    public Product save(Product product) {
        product.setId(currentId++);
        productStore.put(product.getId(), product);
        return product;
    }
}
