package com.example.product_catalog_extended.repositories;

import com.example.product_catalog_extended.entities.TransactionProduct;
import com.example.product_catalog_extended.entities.TransactionProductKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionProductRepository extends JpaRepository<TransactionProduct, TransactionProductKey> {
}
