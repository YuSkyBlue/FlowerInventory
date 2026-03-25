package com.flower.inventory.sale.application.port.in;

import java.math.BigDecimal;

public record SaleItemInfo(Long productId, String productName, String barcode, int qty,
                           BigDecimal unitPrice, BigDecimal lineAmount) {
}
