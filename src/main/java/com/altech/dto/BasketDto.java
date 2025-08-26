package com.altech.dto;

import com.altech.domain.Basket;
import com.altech.domain.BasketItem;

import java.util.List;
import java.util.UUID;

public record BasketDto(UUID id, List<BasketItemDto> items) {
    public static BasketDto from(Basket basket) {
        return new BasketDto(basket.getId(), basket.getItems().stream().map(BasketItemDto::from).toList());
    }


    public record BasketItemDto(Long id, Long productId, int quantity) {
        public static BasketItemDto from(BasketItem item) {
            return new BasketItemDto(item.getId(), item.getProduct().getId(), item.getQuantity());
        }
    }
}
