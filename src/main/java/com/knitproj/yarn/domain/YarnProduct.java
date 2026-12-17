package com.knitproj.yarn.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "yarn_products")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class YarnProduct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String brand;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 200)
    private String fiberComposition;

    @Column(name = "length_per_100g", nullable = false, precision = 10, scale = 2)
    private BigDecimal lengthPer100g;

    public YarnProduct(
            String brand,
            String name,
            String fiberComposition,
            BigDecimal lengthPer100g
    ) {
        if (lengthPer100g == null || lengthPer100g.signum() <= 0) {
            throw new IllegalArgumentException("100g당 길이는 0보다 커야 합니다.");
        }

        this.brand = brand;
        this.name = name;
        this.fiberComposition = fiberComposition;
        this.lengthPer100g = lengthPer100g;
    }

    public void update(
            String brand,
            String name,
            String fiberComposition,
            BigDecimal lengthPer100g
    ) {
        if (lengthPer100g == null || lengthPer100g.signum() <= 0) {
            throw new IllegalArgumentException("100g당 길이는 0보다 커야 합니다.");
        }

        this.brand = brand;
        this.name = name;
        this.fiberComposition = fiberComposition;
        this.lengthPer100g = lengthPer100g;
    }
}
