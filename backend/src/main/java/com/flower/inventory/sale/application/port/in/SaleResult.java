package com.flower.inventory.sale.application.port.in;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleResult(Long saleId, String saleNo, BigDecimal subtotalAmount, BigDecimal discountAmount,
                         BigDecimal finalAmount, LocalDateTime createdAt) {
}
