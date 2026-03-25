package com.flower.inventory.label.application.port.in;

import java.math.BigDecimal;

public record LabelDataInfo(Long productId, String productCode, String barcode, String name, BigDecimal salePrice, int printCount) {
}
