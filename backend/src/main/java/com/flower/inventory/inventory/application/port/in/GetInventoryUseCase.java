package com.flower.inventory.inventory.application.port.in;

public interface GetInventoryUseCase {
    InventoryInfo get(Long productId);
}
