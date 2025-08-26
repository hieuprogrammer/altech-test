package com.altech;

import com.altech.domain.*;
import com.altech.service.DealEngine;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class DealEngineTest {

    private final DealEngine dealEngine = new DealEngine();

    @Test
    void testNthItemDiscount() {
        Product p = new Product();
        p.setPrice(BigDecimal.valueOf(100));


        Deal d = new Deal();
        d.setProduct(p);
        d.setType(DealType.NTH_ITEM_PERCENT_OFF);
        d.setTriggerQty(2);
        d.setNthItem(2);
        d.setPercentOff(BigDecimal.valueOf(50));
        d.setExpiresAt(Instant.now().plusSeconds(3600));


        BasketItem item = new BasketItem();
        item.setProduct(p);
        item.setQuantity(2);


        BigDecimal discount = dealEngine.computeDiscount(item, List.of(d), Instant.now());
        assertThat(discount).isEqualByComparingTo("50");
    }


    @Test
    void testNoDiscountIfExpired() {
        Product p = new Product();
        p.setPrice(BigDecimal.valueOf(100));


        Deal d = new Deal();
        d.setProduct(p);
        d.setType(DealType.NTH_ITEM_PERCENT_OFF);
        d.setTriggerQty(2);
        d.setNthItem(2);
        d.setPercentOff(BigDecimal.valueOf(50));
        d.setExpiresAt(Instant.now().minusSeconds(3600));


        BasketItem item = new BasketItem();
        item.setProduct(p);
        item.setQuantity(2);


        BigDecimal discount = dealEngine.computeDiscount(item, List.of(d), Instant.now());
        assertThat(discount).isEqualByComparingTo("0");
    }

}
