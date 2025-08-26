package com.altech.repository;

import com.altech.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByCategoryContainingIgnoreCaseAndPriceBetweenAndStockGreaterThanEqual(
            String category, BigDecimal minPrice, BigDecimal maxPrice, int stock, Pageable pageable);
}
