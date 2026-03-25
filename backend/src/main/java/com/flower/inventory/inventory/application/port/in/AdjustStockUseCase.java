package com.flower.inventory.inventory.application.port.in;

public interface AdjustStockUseCase {
    InventoryInfo adjust(AdjustStockCommand command);
}
