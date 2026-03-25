package com.flower.inventory.core.model

import kotlinx.serialization.Serializable

@Serializable
enum class ProductCategory { PLANT, POT, SOIL, SEEDLING }

@Serializable
enum class ProductStatus { ACTIVE, INACTIVE }

@Serializable
enum class InventoryTransactionType { INBOUND, SALE, OUTBOUND, DISPOSAL, ADJUSTMENT }

@Serializable
enum class PaymentMethod { CASH, CARD, TRANSFER }

@Serializable
enum class SaleStatus { COMPLETED, CANCELED }

@Serializable
data class ProductResponse(
    val id: Long,
    val productCode: String,
    val barcode: String,
    val name: String,
    val category: ProductCategory,
    val purchasePrice: Double,
    val salePrice: Double,
    val unit: String,
    val status: ProductStatus,
    val description: String? = null,
    val createdAt: String,
    val updatedAt: String,
)

@Serializable
data class RegisterProductRequest(
    val name: String,
    val category: ProductCategory,
    val purchasePrice: Double,
    val salePrice: Double,
    val unit: String,
    val description: String? = null,
)

@Serializable
data class InventoryResponse(
    val productId: Long,
    val productCode: String,
    val name: String,
    val currentQty: Int,
    val updatedAt: String,
)

@Serializable
data class InventoryTransactionResponse(
    val id: Long,
    val productId: Long,
    val transactionType: InventoryTransactionType,
    val qty: Int,
    val beforeQty: Int,
    val afterQty: Int,
    val reason: String? = null,
    val referenceType: String? = null,
    val referenceId: Long? = null,
    val createdBy: String? = null,
    val createdAt: String,
)

@Serializable
data class ReceiveStockRequest(
    val productId: Long,
    val qty: Int,
    val reason: String? = null,
    val createdBy: String? = null,
)

@Serializable
data class ReleaseStockRequest(
    val productId: Long,
    val qty: Int,
    val transactionType: InventoryTransactionType,
    val reason: String? = null,
    val createdBy: String? = null,
)

@Serializable
data class AdjustStockRequest(
    val productId: Long,
    val qty: Int,
    val reason: String? = null,
    val createdBy: String? = null,
)

@Serializable
data class CreateSaleItemRequest(
    val barcode: String,
    val qty: Int,
)

@Serializable
data class CreateSaleRequest(
    val items: List<CreateSaleItemRequest>,
    val discountAmount: Double? = null,
    val paymentMethod: PaymentMethod,
    val createdBy: String? = null,
)

@Serializable
data class SaleResultResponse(
    val saleId: Long,
    val saleNo: String,
    val subtotalAmount: Double,
    val discountAmount: Double,
    val finalAmount: Double,
    val createdAt: String,
)

@Serializable
data class SaleItemResponse(
    val productId: Long,
    val productName: String,
    val barcode: String,
    val qty: Int,
    val unitPrice: Double,
    val lineAmount: Double,
)

@Serializable
data class SaleDetailResponse(
    val saleId: Long,
    val saleNo: String,
    val subtotalAmount: Double,
    val discountAmount: Double,
    val finalAmount: Double,
    val paymentMethod: PaymentMethod,
    val saleStatus: SaleStatus,
    val createdBy: String? = null,
    val createdAt: String,
    val items: List<SaleItemResponse>,
)

@Serializable
data class LabelDataResponse(
    val productId: Long,
    val productCode: String,
    val barcode: String,
    val name: String,
    val salePrice: Double,
    val printCount: Int,
)

@Serializable
data class RecordLabelPrintRequest(
    val productId: Long,
    val labelType: String,
    val printedCount: Int,
    val printedBy: String? = null,
)
