package com.altech.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateProductDto(
        @NotBlank String sku,
        @NotBlank String name,
        String category,
        @NotNull @Min(0) BigDecimal price,
        @Min(0) int stock
) {}
