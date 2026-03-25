package com.flower.inventory.product.application.port.in;

import com.flower.inventory.product.domain.ProductCategory;

import java.math.BigDecimal;

public record RegisterProductCommand(
        String name,
        ProductCategory category,
        BigDecimal purchasePrice,
        BigDecimal salePrice,
        String unit,
        String description
) {
}
