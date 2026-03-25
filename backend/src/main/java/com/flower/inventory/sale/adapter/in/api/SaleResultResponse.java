package com.flower.inventory.sale.adapter.in.api;

import com.flower.inventory.sale.application.port.in.SaleResult;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SaleResultResponse(Long saleId, String saleNo, BigDecimal subtotalAmount, BigDecimal discountAmount,
                                 BigDecimal finalAmount, LocalDateTime createdAt) {
    public static SaleResultResponse from(SaleResult result) {
        return new SaleResultResponse(result.saleId(), result.saleNo(), result.subtotalAmount(),
                result.discountAmount(), result.finalAmount(), result.createdAt());
    }
}
