package com.altech.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Getter
@Setter
public class Deal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Product product;

    @Enumerated(EnumType.STRING)
    private DealType type;

    private int triggerQty;
    private int nthItem;
    private BigDecimal percentOff;
    private Instant expiresAt;

    public boolean isActive(Instant now) {
        return expiresAt == null || now.isBefore(expiresAt);
    }

}
