package com.flower.inventory.inventory.adapter.in.api;

import com.flower.inventory.inventory.application.port.in.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventories")
public class InventoryApiController {

    private final GetInventoryUseCase getInventoryUseCase;
    private final ReceiveStockUseCase receiveStockUseCase;
    private final ReleaseStockUseCase releaseStockUseCase;
    private final AdjustStockUseCase adjustStockUseCase;
    private final GetInventoryTransactionsUseCase getInventoryTransactionsUseCase;

    public InventoryApiController(GetInventoryUseCase getInventoryUseCase,
                                  ReceiveStockUseCase receiveStockUseCase,
                                  ReleaseStockUseCase releaseStockUseCase,
                                  AdjustStockUseCase adjustStockUseCase,
                                  GetInventoryTransactionsUseCase getInventoryTransactionsUseCase) {
        this.getInventoryUseCase = getInventoryUseCase;
        this.receiveStockUseCase = receiveStockUseCase;
        this.releaseStockUseCase = releaseStockUseCase;
        this.adjustStockUseCase = adjustStockUseCase;
        this.getInventoryTransactionsUseCase = getInventoryTransactionsUseCase;
    }

    @GetMapping("/{productId}")
    public InventoryResponse get(@PathVariable Long productId) {
        return InventoryResponse.from(getInventoryUseCase.get(productId));
    }

    @GetMapping("/{productId}/transactions")
    public List<InventoryTransactionResponse> transactions(@PathVariable Long productId) {
        return getInventoryTransactionsUseCase.getByProductId(productId)
                .stream()
                .map(InventoryTransactionResponse::from)
                .toList();
    }

    @PostMapping("/inbound")
    public InventoryResponse inbound(@RequestBody @Valid ReceiveStockRequest request) {
        return InventoryResponse.from(receiveStockUseCase.receive(request.toCommand()));
    }

    @PostMapping("/outbound")
    public InventoryResponse outbound(@RequestBody @Valid ReleaseStockRequest request) {
        return InventoryResponse.from(releaseStockUseCase.release(request.toCommand()));
    }

    @PostMapping("/adjust")
    public InventoryResponse adjust(@RequestBody @Valid AdjustStockRequest request) {
        return InventoryResponse.from(adjustStockUseCase.adjust(request.toCommand()));
    }
}
