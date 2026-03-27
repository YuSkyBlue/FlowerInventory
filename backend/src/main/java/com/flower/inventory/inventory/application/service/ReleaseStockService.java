package com.flower.inventory.inventory.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.inventory.application.port.in.InventoryInfo;
import com.flower.inventory.inventory.application.port.in.ReleaseStockCommand;
import com.flower.inventory.inventory.application.port.in.ReleaseStockUseCase;
import com.flower.inventory.inventory.application.port.out.LoadInventoryPort;
import com.flower.inventory.inventory.application.port.out.SaveInventoryPort;
import com.flower.inventory.inventory.application.port.out.SaveInventoryTransactionPort;
import com.flower.inventory.inventory.domain.Inventory;
import com.flower.inventory.inventory.domain.InventoryTransaction;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import com.flower.inventory.product.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReleaseStockService implements ReleaseStockUseCase {

    private final LoadInventoryPort loadInventoryPort;
    private final SaveInventoryPort saveInventoryPort;
    private final SaveInventoryTransactionPort saveInventoryTransactionPort;
    private final LoadProductPort loadProductPort;

    public ReleaseStockService(LoadInventoryPort loadInventoryPort,
                               SaveInventoryPort saveInventoryPort,
                               SaveInventoryTransactionPort saveInventoryTransactionPort,
                               LoadProductPort loadProductPort) {
        this.loadInventoryPort = loadInventoryPort;
        this.saveInventoryPort = saveInventoryPort;
        this.saveInventoryTransactionPort = saveInventoryTransactionPort;
        this.loadProductPort = loadProductPort;
    }

    @Override
    public InventoryInfo release(ReleaseStockCommand command) {
        Product product = loadProductPort.loadById(command.productId())
                .orElseThrow(() -> new NotFoundException("Product not found: " + command.productId()));
        Inventory before = loadInventoryPort.loadInventoryByProductId(command.productId())
                .orElse(Inventory.initialize(command.productId()));
        Inventory after = saveInventoryPort.save(before.release(command.qty()));
        saveInventoryTransactionPort.save(
                InventoryTransaction.create(
                        command.productId(),
                        command.transactionType(),
                        command.qty(),
                        before.getCurrentQty(),
                        after.getCurrentQty(),
                        command.reason(),
                        command.transactionType().name(),
                        null,
                        command.createdBy()
                )
        );
        return InventoryInfoMapper.toInfo(product, after);
    }
}
