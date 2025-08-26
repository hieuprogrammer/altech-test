package com.altech.dto;

import com.altech.domain.Deal;
import com.altech.domain.DealType;

import java.math.BigDecimal;
import java.time.Instant;

public record DealDto(Long id, Long productId, DealType type, int triggerQty, int nthItem,
                      BigDecimal percentOff, Instant expiresAt) {
    public static DealDto from(Deal d) {
        return new DealDto(d.getId(), d.getProduct().getId(), d.getType(), d.getTriggerQty(),
                d.getNthItem(), d.getPercentOff(), d.getExpiresAt());
    }
}
