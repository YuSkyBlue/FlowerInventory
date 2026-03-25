package com.flower.inventory.sale.application.port.in;

import com.flower.inventory.sale.domain.PaymentMethod;
import com.flower.inventory.sale.domain.SaleStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record SaleDetail(
        Long saleId,
        String saleNo,
        BigDecimal subtotalAmount,
        BigDecimal discountAmount,
        BigDecimal finalAmount,
        PaymentMethod paymentMethod,
        SaleStatus saleStatus,
        String createdBy,
        LocalDateTime createdAt,
        List<SaleItemInfo> items
) {
}
