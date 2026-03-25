package com.flower.inventory.inventory.application.port.in;

import com.flower.inventory.inventory.domain.InventoryTransaction;
import com.flower.inventory.inventory.domain.InventoryTransactionType;

import java.time.LocalDateTime;

public record InventoryTransactionInfo(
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
    public static InventoryTransactionInfo from(InventoryTransaction transaction) {
        return new InventoryTransactionInfo(
                transaction.getId(), transaction.getProductId(), transaction.getTransactionType(),
                transaction.getQty(), transaction.getBeforeQty(), transaction.getAfterQty(),
                transaction.getReason(), transaction.getReferenceType(), transaction.getReferenceId(),
                transaction.getCreatedBy(), transaction.getCreatedAt()
        );
    }
}
