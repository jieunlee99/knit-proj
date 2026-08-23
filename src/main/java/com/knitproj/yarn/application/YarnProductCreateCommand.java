package com.knitproj.yarn.application;

import java.math.BigDecimal;

public record YarnProductCreateCommand(
        String brand,
        String name,
        String fiberComposition,
        BigDecimal lengthPer100g
) {
}