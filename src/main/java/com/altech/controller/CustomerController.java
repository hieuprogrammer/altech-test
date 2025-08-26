package com.altech.controller;

import com.altech.domain.Basket;
import com.altech.dto.*;
import com.altech.repository.BasketRepository;
import com.altech.repository.ProductRepository;
import com.altech.service.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class CustomerController {

    private final ProductRepository productRepository;
    private final BasketRepository basketRepository;
    private final BasketService basketService;

    @GetMapping("/products")
    public Page<ProductDto> searchProducts(
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "0") BigDecimal minPrice,
            @RequestParam(defaultValue = "9999999") BigDecimal maxPrice,
            @RequestParam(defaultValue = "true") boolean available,
            @PageableDefault(size = 20) Pageable pageable
    ) {
        int minStock = available ? 1 : 0;
        return productRepository
                .findByCategoryContainingIgnoreCaseAndPriceBetweenAndStockGreaterThanEqual(
                        category, minPrice, maxPrice, minStock, pageable)
                .map(ProductDto::from);
    }

    @PostMapping("/baskets")
    @ResponseStatus(HttpStatus.CREATED)
    public BasketDto createBasket() {
        return BasketDto.from(basketRepository.save(new Basket()));
    }

    @PostMapping("/baskets/{id}/items")
    public BasketDto addItem(@PathVariable UUID id, @RequestBody AddItemDto req) {
        return BasketDto.from(basketService.addItem(id, req.productId(), req.qty()));
    }

    @GetMapping("/baskets/{id}/receipt")
    public ReceiptDto getReceipt(@PathVariable UUID id) {
        return basketService.getReceipt(id);
    }

}
