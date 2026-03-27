package com.flower.inventory.inventory.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.inventory.application.port.in.GetInventoryUseCase;
import com.flower.inventory.inventory.application.port.in.InventoryInfo;
import com.flower.inventory.inventory.application.port.out.LoadInventoryPort;
import com.flower.inventory.inventory.domain.Inventory;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import com.flower.inventory.product.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class GetInventoryService implements GetInventoryUseCase {

    private final LoadInventoryPort loadInventoryPort;
    private final LoadProductPort loadProductPort;

    public GetInventoryService(LoadInventoryPort loadInventoryPort, LoadProductPort loadProductPort) {
        this.loadInventoryPort = loadInventoryPort;
        this.loadProductPort = loadProductPort;
    }

    @Override
    public InventoryInfo get(Long productId) {
        Product product = loadProductPort.loadById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found: " + productId));
        Inventory inventory = loadInventoryPort.loadInventoryByProductId(productId)
                .orElse(Inventory.initialize(productId));
        return InventoryInfoMapper.toInfo(product, inventory);
    }
}
