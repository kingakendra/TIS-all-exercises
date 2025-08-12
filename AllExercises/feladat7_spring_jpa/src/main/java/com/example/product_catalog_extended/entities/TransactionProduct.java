package com.example.product_catalog_extended.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "transaction_products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class TransactionProduct {
    @EqualsAndHashCode.Include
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
