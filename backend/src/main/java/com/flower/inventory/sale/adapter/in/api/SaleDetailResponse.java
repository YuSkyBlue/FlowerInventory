package com.flower.inventory.sale.adapter.in.api;

import com.flower.inventory.sale.application.port.in.SaleDetail;
import com.flower.inventory.sale.application.port.in.SaleItemInfo;
import com.flower.inventory.sale.domain.PaymentMethod;
import com.flower.inventory.sale.domain.SaleStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record SaleDetailResponse(
        Long saleId,
        String saleNo,
        BigDecimal subtotalAmount,
        BigDecimal discountAmount,
        BigDecimal finalAmount,
        PaymentMethod paymentMethod,
        SaleStatus saleStatus,
        String createdBy,
        LocalDateTime createdAt,
        List<SaleItemResponse> items
) {
    public static SaleDetailResponse from(SaleDetail detail) {
        return new SaleDetailResponse(
                detail.saleId(), detail.saleNo(), detail.subtotalAmount(), detail.discountAmount(), detail.finalAmount(),
                detail.paymentMethod(), detail.saleStatus(), detail.createdBy(), detail.createdAt(),
                detail.items().stream().map(SaleItemResponse::from).toList()
        );
    }

    public record SaleItemResponse(Long productId, String productName, String barcode, int qty, BigDecimal unitPrice, BigDecimal lineAmount) {
        public static SaleItemResponse from(SaleItemInfo item) {
            return new SaleItemResponse(item.productId(), item.productName(), item.barcode(), item.qty(), item.unitPrice(), item.lineAmount());
        }
    }
}
