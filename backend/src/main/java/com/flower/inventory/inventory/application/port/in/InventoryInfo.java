package com.flower.inventory.inventory.application.port.in;

import java.time.LocalDateTime;

public record InventoryInfo(Long productId, String productCode, String name, int currentQty, LocalDateTime updatedAt) {
}
