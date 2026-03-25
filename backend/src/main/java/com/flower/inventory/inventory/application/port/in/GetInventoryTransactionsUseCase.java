package com.flower.inventory.inventory.application.port.in;

import java.util.List;

public interface GetInventoryTransactionsUseCase {
    List<InventoryTransactionInfo> getByProductId(Long productId);
}
