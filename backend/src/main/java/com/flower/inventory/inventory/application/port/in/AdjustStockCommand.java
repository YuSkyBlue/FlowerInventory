package com.flower.inventory.inventory.application.port.in;

public record AdjustStockCommand(Long productId, int qty, String reason, String createdBy) {
}
