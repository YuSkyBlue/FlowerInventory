package com.flower.inventory.feature.inventory

import com.flower.inventory.core.model.AdjustStockRequest
import com.flower.inventory.core.model.InventoryResponse
import com.flower.inventory.core.model.InventoryTransactionResponse
import com.flower.inventory.core.model.ReceiveStockRequest
import com.flower.inventory.core.model.ReleaseStockRequest
import com.flower.inventory.core.network.FlowerApiClient
import com.flower.inventory.core.network.NetworkResult

class InventoryRepository(private val api: FlowerApiClient) {
    suspend fun getInventory(productId: Long): NetworkResult<InventoryResponse> =
        api.get("/api/inventories/$productId")

    suspend fun getTransactions(productId: Long): NetworkResult<List<InventoryTransactionResponse>> =
        api.get("/api/inventories/$productId/transactions")

    suspend fun inbound(request: ReceiveStockRequest): NetworkResult<InventoryResponse> =
        api.post("/api/inventories/inbound", request)

    suspend fun outbound(request: ReleaseStockRequest): NetworkResult<InventoryResponse> =
        api.post("/api/inventories/outbound", request)

    suspend fun adjust(request: AdjustStockRequest): NetworkResult<InventoryResponse> =
        api.post("/api/inventories/adjust", request)
}
