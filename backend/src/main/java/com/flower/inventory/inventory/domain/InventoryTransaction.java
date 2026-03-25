package com.flower.inventory.inventory.domain;

import java.time.LocalDateTime;

public class InventoryTransaction {

    private final Long id;
    private final Long productId;
    private final InventoryTransactionType transactionType;
    private final int qty;
    private final int beforeQty;
    private final int afterQty;
    private final String reason;
    private final String referenceType;
    private final Long referenceId;
    private final String createdBy;
    private final LocalDateTime createdAt;

    public InventoryTransaction(Long id, Long productId, InventoryTransactionType transactionType, int qty,
                                int beforeQty, int afterQty, String reason, String referenceType,
                                Long referenceId, String createdBy, LocalDateTime createdAt) {
        this.id = id;
        this.productId = productId;
        this.transactionType = transactionType;
        this.qty = qty;
        this.beforeQty = beforeQty;
        this.afterQty = afterQty;
        this.reason = reason;
        this.referenceType = referenceType;
        this.referenceId = referenceId;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
    }

    public static InventoryTransaction create(Long productId, InventoryTransactionType type, int qty,
                                              int beforeQty, int afterQty, String reason,
                                              String referenceType, Long referenceId, String createdBy) {
        return new InventoryTransaction(null, productId, type, qty, beforeQty, afterQty, reason,
                referenceType, referenceId, createdBy, LocalDateTime.now());
    }

    public Long getId() { return id; }
    public Long getProductId() { return productId; }
    public InventoryTransactionType getTransactionType() { return transactionType; }
    public int getQty() { return qty; }
    public int getBeforeQty() { return beforeQty; }
    public int getAfterQty() { return afterQty; }
    public String getReason() { return reason; }
    public String getReferenceType() { return referenceType; }
    public Long getReferenceId() { return referenceId; }
    public String getCreatedBy() { return createdBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
