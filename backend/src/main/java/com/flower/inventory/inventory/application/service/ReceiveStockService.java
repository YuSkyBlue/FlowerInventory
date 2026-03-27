package com.flower.inventory.inventory.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.inventory.application.port.in.InventoryInfo;
import com.flower.inventory.inventory.application.port.in.ReceiveStockCommand;
import com.flower.inventory.inventory.application.port.in.ReceiveStockUseCase;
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
public class ReceiveStockService implements ReceiveStockUseCase {

    private final LoadInventoryPort loadInventoryPort;
    private final SaveInventoryPort saveInventoryPort;
    private final SaveInventoryTransactionPort saveInventoryTransactionPort;
    private final LoadProductPort loadProductPort;

    public ReceiveStockService(LoadInventoryPort loadInventoryPort,
                               SaveInventoryPort saveInventoryPort,
                               SaveInventoryTransactionPort saveInventoryTransactionPort,
                               LoadProductPort loadProductPort) {
        this.loadInventoryPort = loadInventoryPort;
        this.saveInventoryPort = saveInventoryPort;
        this.saveInventoryTransactionPort = saveInventoryTransactionPort;
        this.loadProductPort = loadProductPort;
    }

    @Override
    public InventoryInfo receive(ReceiveStockCommand command) {
        Product product = loadProductPort.loadById(command.productId())
                .orElseThrow(() -> new NotFoundException("Product not found: " + command.productId()));
        Inventory before = loadInventoryPort.loadInventoryByProductId(command.productId())
                .orElse(Inventory.initialize(command.productId()));
        Inventory after = saveInventoryPort.save(before.receive(command.qty()));
        saveInventoryTransactionPort.save(
                InventoryTransaction.create(
                        command.productId(),
                        InventoryTransactionType.INBOUND,
                        command.qty(),
                        before.getCurrentQty(),
                        after.getCurrentQty(),
                        command.reason(),
                        "INBOUND",
                        null,
                        command.createdBy()
                )
        );
        return InventoryInfoMapper.toInfo(product, after);
    }
}
