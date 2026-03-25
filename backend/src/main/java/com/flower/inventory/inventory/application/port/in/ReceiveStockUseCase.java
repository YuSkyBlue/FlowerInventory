package com.flower.inventory.inventory.application.port.in;

public interface ReceiveStockUseCase {
    InventoryInfo receive(ReceiveStockCommand command);
}
