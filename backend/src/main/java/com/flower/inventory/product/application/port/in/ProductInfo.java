package com.flower.inventory.product.application.port.in;

import com.flower.inventory.product.domain.Product;
import com.flower.inventory.product.domain.ProductCategory;
import com.flower.inventory.product.domain.ProductStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductInfo(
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
    public static ProductInfo from(Product product) {
        return new ProductInfo(
                product.getId(),
                product.getProductCode(),
                product.getBarcode(),
                product.getName(),
                product.getCategory(),
                product.getPurchasePrice(),
                product.getSalePrice(),
                product.getUnit(),
                product.getStatus(),
                product.getDescription(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
