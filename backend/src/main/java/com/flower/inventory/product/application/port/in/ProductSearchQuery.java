package com.flower.inventory.product.application.port.in;

import com.flower.inventory.product.domain.ProductCategory;

public record ProductSearchQuery(
        String keyword,
        ProductCategory category
) {
}
