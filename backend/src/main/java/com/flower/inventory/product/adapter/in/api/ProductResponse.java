package com.flower.inventory.product.adapter.in.api;

import com.flower.inventory.product.application.port.in.ProductInfo;
import com.flower.inventory.product.domain.ProductCategory;
import com.flower.inventory.product.domain.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
        Long id,
        String productCode,
        String barcode,
        String name,
        ProductCategory category,
        BigDecimal purchasePrice,
        BigDecimal salePrice,
        String unit,
        ProductStatus status,
        String description,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static ProductResponse from(ProductInfo info) {
        return new ProductResponse(
                info.id(), info.productCode(), info.barcode(), info.name(), info.category(),
                info.purchasePrice(), info.salePrice(), info.unit(), info.status(),
                info.description(), info.createdAt(), info.updatedAt()
        );
    }
}
