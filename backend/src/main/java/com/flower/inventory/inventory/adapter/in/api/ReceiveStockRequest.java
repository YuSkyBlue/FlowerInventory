package com.flower.inventory.inventory.adapter.in.api;

import com.flower.inventory.inventory.application.port.in.ReceiveStockCommand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReceiveStockRequest(
        @NotNull Long productId,
        @Min(1) int qty,
        String reason,
        String createdBy
) {
    public ReceiveStockCommand toCommand() {
        return new ReceiveStockCommand(productId, qty, reason, createdBy);
    }
}
