package com.flower.inventory.inventory.application.service;

import com.flower.inventory.inventory.application.port.in.GetInventoryTransactionsUseCase;
import com.flower.inventory.inventory.application.port.in.InventoryTransactionInfo;
import com.flower.inventory.inventory.application.port.out.LoadInventoryTransactionsPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class GetInventoryTransactionsService implements GetInventoryTransactionsUseCase {

    private final LoadInventoryTransactionsPort loadInventoryTransactionsPort;

    public GetInventoryTransactionsService(LoadInventoryTransactionsPort loadInventoryTransactionsPort) {
        this.loadInventoryTransactionsPort = loadInventoryTransactionsPort;
    }

    @Override
    public List<InventoryTransactionInfo> getByProductId(Long productId) {
        return loadInventoryTransactionsPort.loadTransactionsByProductId(productId)
                .stream()
                .map(InventoryTransactionInfo::from)
                .toList();
    }
}
