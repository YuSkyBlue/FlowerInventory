package com.flower.inventory.inventory.application.port.in;

import com.flower.inventory.inventory.domain.InventoryTransactionType;

public record ReleaseStockCommand(Long productId, int qty, InventoryTransactionType transactionType, String reason, String createdBy) {
}
