package com.flower.inventory.inventory.application.port.in;

public record ReceiveStockCommand(Long productId, int qty, String reason, String createdBy) {
}
