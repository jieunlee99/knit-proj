package com.knitproj.yarn.api;

import com.knitproj.yarn.application.YarnProductCreateCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record YarnProductCreateRequest(
        @NotBlank String brand,
        @NotBlank String name,
        @NotBlank String fiberComposition,
        @NotNull @Positive BigDecimal lengthPer100g
) {

    public YarnProductCreateCommand toCommand() {
        return new YarnProductCreateCommand(
                brand,
                name,
                fiberComposition,
                lengthPer100g
        );
    }
}