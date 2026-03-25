package com.flower.inventory.inventory.application.service;

import com.flower.inventory.inventory.application.port.in.InventoryInfo;
import com.flower.inventory.inventory.domain.Inventory;
import com.flower.inventory.product.domain.Product;

final class InventoryInfoMapper {

    private InventoryInfoMapper() {
    }

    static InventoryInfo toInfo(Product product, Inventory inventory) {
        return new InventoryInfo(
                product.getId(),
                product.getProductCode(),
                product.getName(),
                inventory.getCurrentQty(),
                inventory.getUpdatedAt()
        );
    }
}
