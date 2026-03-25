package com.flower.inventory.feature.label

import com.flower.inventory.core.model.LabelDataResponse
import com.flower.inventory.core.model.RecordLabelPrintRequest
import com.flower.inventory.core.network.FlowerApiClient
import com.flower.inventory.core.network.NetworkResult

class LabelRepository(private val api: FlowerApiClient) {
    suspend fun getLabel(productId: Long, printCount: Int?): NetworkResult<LabelDataResponse> =
        api.get(
            path = "/api/labels/$productId",
            query = mapOf("printCount" to printCount?.toString()),
        )

    suspend fun recordPrint(request: RecordLabelPrintRequest): NetworkResult<Unit> =
        api.postUnit("/api/labels/print-history", request)
}
