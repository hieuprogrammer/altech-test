package com.altech.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private String name;

    private String category;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private int stock;

    @Version
    private long version;

    public void decreaseStock(int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be > 0");
        if (stock < qty) throw new RuntimeException("Insufficient stock");
        stock -= qty;
    }

}
