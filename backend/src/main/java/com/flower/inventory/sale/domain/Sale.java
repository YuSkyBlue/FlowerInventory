package com.flower.inventory.sale.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Sale {

    private final Long id;
    private final String saleNo;
    private final BigDecimal subtotalAmount;
    private final BigDecimal discountAmount;
    private final BigDecimal finalAmount;
    private final PaymentMethod paymentMethod;
    private final SaleStatus saleStatus;
    private final String createdBy;
    private final LocalDateTime createdAt;

    public Sale(Long id, String saleNo, BigDecimal subtotalAmount, BigDecimal discountAmount,
                BigDecimal finalAmount, PaymentMethod paymentMethod, SaleStatus saleStatus,
                String createdBy, LocalDateTime createdAt) {
        this.id = id;
        this.saleNo = saleNo;
        this.subtotalAmount = subtotalAmount;
        this.discountAmount = discountAmount;
        this.finalAmount = finalAmount;
        this.paymentMethod = paymentMethod;
        this.saleStatus = saleStatus;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public static Sale create(String saleNo, BigDecimal subtotalAmount, BigDecimal discountAmount,
                              PaymentMethod paymentMethod, String createdBy) {
        return new Sale(null, saleNo, subtotalAmount, discountAmount,
                subtotalAmount.subtract(discountAmount), paymentMethod, SaleStatus.COMPLETED, createdBy, LocalDateTime.now());
    }

    public Long getId() { return id; }
    public String getSaleNo() { return saleNo; }
    public BigDecimal getSubtotalAmount() { return subtotalAmount; }
    public BigDecimal getDiscountAmount() { return discountAmount; }
    public BigDecimal getFinalAmount() { return finalAmount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public SaleStatus getSaleStatus() { return saleStatus; }
    public String getCreatedBy() { return createdBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
