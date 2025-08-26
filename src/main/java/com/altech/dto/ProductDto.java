package com.altech.dto;

import com.altech.domain.Product;

import java.math.BigDecimal;

public record ProductDto(Long id, String sku, String name, String category, BigDecimal price, int stock) {
    public static ProductDto from(Product p) {
        return new ProductDto(p.getId(), p.getSku(), p.getName(), p.getCategory(), p.getPrice(), p.getStock());
    }
}
