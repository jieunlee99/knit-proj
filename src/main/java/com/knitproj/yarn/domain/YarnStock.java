package com.knitproj.yarn.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "yarn_stocks")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class YarnStock {

    private static final BigDecimal GRAMS_PER_100G = new BigDecimal("100");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "yarn_product_id", nullable = false)
    private YarnProduct yarnProduct;

    @Column(nullable = false, length = 100)
    private String color;

    @Column(nullable = false, length = 100)
    private String lotNumber;

    @Column(nullable = false)
    private LocalDate purchaseDate;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal remainingWeightGrams;

    public YarnStock(
            YarnProduct yarnProduct,
            String color,
            String lotNumber,
            LocalDate purchaseDate,
            BigDecimal remainingWeightGrams
    ) {
        if (remainingWeightGrams == null || remainingWeightGrams.signum() < 0) {
            throw new IllegalArgumentException("보유 중량은 0 이상이어야 합니다.");
        }

        this.yarnProduct = Objects.requireNonNull(yarnProduct, "실 상품은 필수입니다.");
        this.color = color;
        this.lotNumber = lotNumber;
        this.purchaseDate = purchaseDate;
        this.remainingWeightGrams = remainingWeightGrams;
    }

    public BigDecimal calculateRemainingLengthMeters() {
        return remainingWeightGrams
                .multiply(yarnProduct.getLengthPer100g())
                .divide(GRAMS_PER_100G);
    }
}
