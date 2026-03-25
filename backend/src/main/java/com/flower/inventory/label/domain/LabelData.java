package com.flower.inventory.label.domain;

import java.math.BigDecimal;

public record LabelData(
        Long productId,
        String productCode,
        String barcode,
        String name,
        BigDecimal salePrice,
        int printCount
) {
}
