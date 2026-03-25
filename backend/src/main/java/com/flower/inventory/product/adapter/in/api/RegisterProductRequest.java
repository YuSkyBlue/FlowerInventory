package com.flower.inventory.product.adapter.in.api;

import com.flower.inventory.product.application.port.in.RegisterProductCommand;
import com.flower.inventory.product.domain.ProductCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RegisterProductRequest(
        @NotBlank String name,
        @NotNull ProductCategory category,
        @NotNull @DecimalMin("0.0") BigDecimal purchasePrice,
        @NotNull @DecimalMin("0.0") BigDecimal salePrice,
        @NotBlank String unit,
        String description
) {
    public RegisterProductCommand toCommand() {
        return new RegisterProductCommand(name, category, purchasePrice, salePrice, unit, description);
    }
}
