package com.flower.inventory.inventory.adapter.in.api;

import com.flower.inventory.inventory.application.port.in.InventoryTransactionInfo;
import com.flower.inventory.inventory.domain.InventoryTransactionType;

import java.time.LocalDateTime;

public record InventoryTransactionResponse(
        Long id,
        Long productId,
        InventoryTransactionType transactionType,
        int qty,
        int beforeQty,
        int afterQty,
        String reason,
        String referenceType,
        Long referenceId,
        String createdBy,
        LocalDateTime createdAt
) {
    public static InventoryTransactionResponse from(InventoryTransactionInfo info) {
        return new InventoryTransactionResponse(
                info.id(), info.productId(), info.transactionType(), info.qty(), info.beforeQty(), info.afterQty(),
                info.reason(), info.referenceType(), info.referenceId(), info.createdBy(), info.createdAt()
        );
    }
}
