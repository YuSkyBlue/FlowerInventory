package com.flower.inventory.inventory.adapter.in.api;

import com.flower.inventory.inventory.application.port.in.InventoryInfo;

import java.time.LocalDateTime;

public record InventoryResponse(Long productId, String productCode, String name, int currentQty, LocalDateTime updatedAt) {
    public static InventoryResponse from(InventoryInfo info) {
        return new InventoryResponse(info.productId(), info.productCode(), info.name(), info.currentQty(), info.updatedAt());
    }
}
