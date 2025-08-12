package com.example.product_catalog_extended.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "transaction_products")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionProduct {
    @EmbeddedId
    private TransactionProductKey id;

    @ManyToOne
    @MapsId("transactionId")
    private Transaction transaction;

    @ManyToOne
    @MapsId("productId")
    private Product product;

    private int quantity;


}
