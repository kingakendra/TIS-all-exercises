package com.example.product_catalog_extended.repositories;

import com.example.product_catalog_extended.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
