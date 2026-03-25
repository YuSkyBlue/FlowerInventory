package com.flower.inventory.inventory.adapter.in.api;

import com.flower.inventory.inventory.application.port.in.AdjustStockCommand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AdjustStockRequest(
        @NotNull Long productId,
        @Min(0) int qty,
        String reason,
        String createdBy
) {
    public AdjustStockCommand toCommand() {
        return new AdjustStockCommand(productId, qty, reason, createdBy);
    }
}
