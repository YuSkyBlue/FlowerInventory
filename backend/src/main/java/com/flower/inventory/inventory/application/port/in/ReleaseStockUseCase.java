package com.flower.inventory.inventory.application.port.in;

public interface ReleaseStockUseCase {
    InventoryInfo release(ReleaseStockCommand command);
}
