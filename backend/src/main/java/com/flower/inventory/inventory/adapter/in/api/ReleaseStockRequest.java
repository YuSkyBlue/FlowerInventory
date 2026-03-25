package com.flower.inventory.inventory.adapter.in.api;

import com.flower.inventory.inventory.application.port.in.ReleaseStockCommand;
import com.flower.inventory.inventory.domain.InventoryTransactionType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReleaseStockRequest(
        @NotNull Long productId,
        @Min(1) int qty,
        @NotNull InventoryTransactionType transactionType,
        String reason,
        String createdBy
) {
    public ReleaseStockCommand toCommand() {
        return new ReleaseStockCommand(productId, qty, transactionType, reason, createdBy);
    }
}
