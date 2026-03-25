package com.flower.inventory.product.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Product {

    private final Long id;
    private final String productCode;
    private final String barcode;
    private final String name;
    private final ProductCategory category;
    private final BigDecimal purchasePrice;
    private final BigDecimal salePrice;
    private final String unit;
    private final ProductStatus status;
    private final String description;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public Product(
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
        this.id = id;
        this.productCode = productCode;
        this.barcode = barcode;
        this.name = name;
        this.category = category;
        this.purchasePrice = purchasePrice;
        this.salePrice = salePrice;
        this.unit = unit;
        this.status = status;
        this.description = description;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Product create(
            String productCode,
            String barcode,
            String name,
            ProductCategory category,
            BigDecimal purchasePrice,
            BigDecimal salePrice,
            String unit,
            String description
    ) {
        LocalDateTime now = LocalDateTime.now();
        return new Product(
                null,
                productCode,
                barcode,
                name,
                category,
                purchasePrice,
                salePrice,
                unit,
                ProductStatus.ACTIVE,
                description,
                now,
                now
        );
    }

    public Long getId() { return id; }
    public String getProductCode() { return productCode; }
    public String getBarcode() { return barcode; }
    public String getName() { return name; }
    public ProductCategory getCategory() { return category; }
    public BigDecimal getPurchasePrice() { return purchasePrice; }
    public BigDecimal getSalePrice() { return salePrice; }
    public String getUnit() { return unit; }
    public ProductStatus getStatus() { return status; }
    public String getDescription() { return description; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
