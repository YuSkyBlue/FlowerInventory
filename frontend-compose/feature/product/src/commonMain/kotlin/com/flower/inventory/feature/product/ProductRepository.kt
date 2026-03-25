package com.flower.inventory.feature.product

import com.flower.inventory.core.model.ProductCategory
import com.flower.inventory.core.model.ProductResponse
import com.flower.inventory.core.model.RegisterProductRequest
import com.flower.inventory.core.network.FlowerApiClient
import com.flower.inventory.core.network.NetworkResult

class ProductRepository(private val api: FlowerApiClient) {
    suspend fun search(keyword: String?, category: ProductCategory?): NetworkResult<List<ProductResponse>> =
        api.get(
            path = "/api/products",
            query = mapOf(
                "keyword" to keyword,
                "category" to category?.name,
            ),
        )

    suspend fun getByBarcode(barcode: String): NetworkResult<ProductResponse> =
        api.get("/api/products/barcode/$barcode")

    suspend fun register(request: RegisterProductRequest): NetworkResult<ProductResponse> =
        api.post("/api/products", request)
}
