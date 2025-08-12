package com.example.product_catalog_extended.entities;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class TransactionProductKey implements Serializable {
    private Long transactionId;
    private Long productId;
}
