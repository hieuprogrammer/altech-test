package com.altech.service;

import com.altech.domain.BasketItem;
import com.altech.domain.Deal;
import com.altech.domain.DealType;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Component
public class DealEngine {

    public BigDecimal computeDiscount(BasketItem item, List<Deal> deals, Instant now) {
        BigDecimal discount = BigDecimal.ZERO;
        for (Deal d : deals) {
            if (!d.isActive(now)) continue;


            if (d.getType() == DealType.NTH_ITEM_PERCENT_OFF && item.getQuantity() >= d.getTriggerQty()) {
                int eligible = item.getQuantity() / d.getNthItem();
                BigDecimal perItemDiscount = item.getProduct().getPrice()
                        .multiply(d.getPercentOff())
                        .divide(BigDecimal.valueOf(100));
                discount = discount.add(perItemDiscount.multiply(BigDecimal.valueOf(eligible)));
            }
        }
        return discount;
    }

}
