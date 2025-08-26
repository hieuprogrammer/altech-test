package com.altech.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AddItemDto(
        @NotNull Long productId,
        @Min(1) int qty
) {}
