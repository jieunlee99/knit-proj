package com.knitproj.yarn.api;

import com.knitproj.yarn.application.YarnProductUpdateCommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record YarnProductUpdateRequest(
        @NotBlank String brand,
        @NotBlank String name,
        @NotBlank String fiberComposition,
        @NotNull @Positive BigDecimal lengthPer100g
) {

    public YarnProductUpdateCommand toCommand() {
        return new YarnProductUpdateCommand(
                brand,
                name,
                fiberComposition,
                lengthPer100g
        );
    }
}
