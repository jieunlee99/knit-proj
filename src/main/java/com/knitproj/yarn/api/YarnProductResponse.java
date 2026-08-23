package com.knitproj.yarn.api;

import com.knitproj.yarn.domain.YarnProduct;

import java.math.BigDecimal;

public record YarnProductResponse(
        Long id,
        String brand,
        String name,
        String fiberComposition,
        BigDecimal lengthPer100g
) {

    public static YarnProductResponse from(YarnProduct product) {
        return new YarnProductResponse(
                product.getId(),
                product.getBrand(),
                product.getName(),
                product.getFiberComposition(),
                product.getLengthPer100g()
        );
    }
}