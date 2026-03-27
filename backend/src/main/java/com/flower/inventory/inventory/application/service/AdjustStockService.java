package com.flower.inventory.inventory.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.inventory.application.port.in.AdjustStockCommand;
import com.flower.inventory.inventory.application.port.in.AdjustStockUseCase;
import com.flower.inventory.inventory.application.port.in.InventoryInfo;
import com.flower.inventory.inventory.application.port.out.LoadInventoryPort;
import com.flower.inventory.inventory.application.port.out.SaveInventoryPort;
import com.flower.inventory.inventory.application.port.out.SaveInventoryTransactionPort;
import com.flower.inventory.inventory.domain.Inventory;
import com.flower.inventory.inventory.domain.InventoryTransaction;
import com.flower.inventory.inventory.domain.InventoryTransactionType;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import com.flower.inventory.product.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdjustStockService implements AdjustStockUseCase {

    private final LoadInventoryPort loadInventoryPort;
    private final SaveInventoryPort saveInventoryPort;
    private final SaveInventoryTransactionPort saveInventoryTransactionPort;
    private final LoadProductPort loadProductPort;

    public AdjustStockService(LoadInventoryPort loadInventoryPort,
                              SaveInventoryPort saveInventoryPort,
                              SaveInventoryTransactionPort saveInventoryTransactionPort,
                              LoadProductPort loadProductPort) {
        this.loadInventoryPort = loadInventoryPort;
        this.saveInventoryPort = saveInventoryPort;
        this.saveInventoryTransactionPort = saveInventoryTransactionPort;
        this.loadProductPort = loadProductPort;
    }

    @Override
    public InventoryInfo adjust(AdjustStockCommand command) {
        Product product = loadProductPort.loadById(command.productId())
                .orElseThrow(() -> new NotFoundException("Product not found: " + command.productId()));
        Inventory before = loadInventoryPort.loadInventoryByProductId(command.productId())
                .orElse(Inventory.initialize(command.productId()));
        Inventory after = saveInventoryPort.save(before.adjustTo(command.qty()));
        int delta = Math.abs(after.getCurrentQty() - before.getCurrentQty());
        saveInventoryTransactionPort.save(
                InventoryTransaction.create(
                        command.productId(),
                        InventoryTransactionType.ADJUSTMENT,
                        delta,
                        before.getCurrentQty(),
                        after.getCurrentQty(),
                        command.reason(),
                        "ADJUSTMENT",
                        null,
                        command.createdBy()
                )
        );
        return InventoryInfoMapper.toInfo(product, after);
    }
}
