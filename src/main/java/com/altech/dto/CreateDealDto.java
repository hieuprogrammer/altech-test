package com.altech.dto;

import com.altech.domain.DealType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

public record CreateDealDto(
        @NotNull Long productId,
        @NotNull DealType type,
        @Min(1) int triggerQty,
        @Min(1) int nthItem,
        @Min(0) BigDecimal percentOff,
        Instant expiresAt
) {}
