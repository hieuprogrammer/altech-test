package com.altech.dto;

import java.math.BigDecimal;

public record ReceiptDto(BigDecimal subtotal, BigDecimal discount, BigDecimal total) {
}
