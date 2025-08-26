package com.altech.controller;

import com.altech.domain.Deal;
import com.altech.domain.Product;
import com.altech.dto.CreateDealDto;
import com.altech.dto.CreateProductDto;
import com.altech.dto.DealDto;
import com.altech.dto.ProductDto;
import com.altech.repository.DealRepository;
import com.altech.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ProductRepository productRepository;
    private final DealRepository dealRepository;

    @PostMapping("/products")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductDto createProduct(@RequestBody CreateProductDto req) {
        Product p = new Product();
        p.setSku(req.sku());
        p.setName(req.name());
        p.setCategory(req.category());
        p.setPrice(req.price());
        p.setStock(req.stock());
        return ProductDto.from(productRepository.save(p));
    }

    @DeleteMapping("/products/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
    }

    @GetMapping("/products")
    public Page<ProductDto> listProducts(Pageable pageable) {
        return productRepository.findAll(pageable).map(ProductDto::from);
    }

    @PostMapping("/deals")
    @ResponseStatus(HttpStatus.CREATED)
    public DealDto createDeal(@RequestBody CreateDealDto req) {
        Product p = productRepository.findById(req.productId()).orElseThrow();
        Deal d = new Deal();
        d.setProduct(p);
        d.setType(req.type());
        d.setTriggerQty(req.triggerQty());
        d.setNthItem(req.nthItem());
        d.setPercentOff(req.percentOff());
        d.setExpiresAt(req.expiresAt());
        return DealDto.from(dealRepository.save(d));
    }

    @DeleteMapping("/deals/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDeal(@PathVariable Long id) {
        dealRepository.deleteById(id);
    }

    @GetMapping("/deals")
    public Page<DealDto> listDeals(Pageable pageable) {
        return dealRepository.findAll(pageable).map(DealDto::from);
    }

}
