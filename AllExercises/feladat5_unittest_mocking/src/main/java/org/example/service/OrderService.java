package org.example.service;

public class OrderService {
    private final ProductRepository repository;

    public OrderService(ProductRepository repository) {
        this.repository = repository;
    }

    public double calculateTotalPrice(String productId, int quantity, double taxRate) {
        Product product = repository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        double subtotal = product.getPrice() * quantity;
        return subtotal + (subtotal * taxRate);
    }
}