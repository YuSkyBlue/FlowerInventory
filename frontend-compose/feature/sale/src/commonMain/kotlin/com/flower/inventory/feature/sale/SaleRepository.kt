package com.flower.inventory.feature.sale

import com.flower.inventory.core.model.CreateSaleRequest
import com.flower.inventory.core.model.SaleDetailResponse
import com.flower.inventory.core.model.SaleResultResponse
import com.flower.inventory.core.network.FlowerApiClient
import com.flower.inventory.core.network.NetworkResult

class SaleRepository(private val api: FlowerApiClient) {
    suspend fun create(request: CreateSaleRequest): NetworkResult<SaleResultResponse> =
        api.post("/api/sales", request)

    suspend fun getDetail(saleId: Long): NetworkResult<SaleDetailResponse> =
        api.get("/api/sales/$saleId")
}
