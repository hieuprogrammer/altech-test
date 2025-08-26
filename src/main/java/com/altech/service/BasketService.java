package com.altech.service;

import com.altech.domain.Basket;
import com.altech.domain.BasketItem;
import com.altech.domain.Deal;
import com.altech.domain.Product;
import com.altech.dto.ReceiptDto;
import com.altech.exception.InsufficientStockException;
import com.altech.repository.BasketItemRepository;
import com.altech.repository.BasketRepository;
import com.altech.repository.DealRepository;
import com.altech.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BasketService {


    private final ProductRepository productRepository;
    private final BasketRepository basketRepository;
    private final BasketItemRepository basketItemRepository;
    private final DealRepository dealRepository;
    private final DealEngine dealEngine;


    @Transactional
    public Basket addItem(UUID basketId, Long productId, int qty) {
        Basket basket = basketRepository.findById(basketId).orElseThrow();
        int attempts = 0;
        while (true) {
            try {
                Product product = productRepository.findById(productId).orElseThrow();
                if (product.getStock() < qty) {
                    throw new InsufficientStockException("Not enough stock for product: " + product.getSku());
                }
                product.decreaseStock(qty);


                BasketItem item = new BasketItem();
                item.setBasket(basket);
                item.setProduct(product);
                item.setQuantity(qty);
                basket.getItems().add(item);


                return basket;
            } catch (ObjectOptimisticLockingFailureException e) {
                if (++attempts >= 3) throw e;
            }
        }
    }


    @Transactional(readOnly = true)
    public ReceiptDto getReceipt(UUID basketId) {
        Basket basket = basketRepository.findById(basketId).orElseThrow();


        BigDecimal subtotal = BigDecimal.ZERO;
        BigDecimal discount = BigDecimal.ZERO;


        for (BasketItem item : basket.getItems()) {
            BigDecimal lineTotal = item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            subtotal = subtotal.add(lineTotal);


            List<Deal> deals = dealRepository.findByProductId(item.getProduct().getId());
            discount = discount.add(dealEngine.computeDiscount(item, deals, Instant.now()));
        }


        return new ReceiptDto(subtotal, discount, subtotal.subtract(discount));
    }

}
