package com.flower.inventory.core.model

fun ProductCategory.displayName(): String = when (this) {
    ProductCategory.PLANT -> "식물"
    ProductCategory.POT -> "화분"
    ProductCategory.SOIL -> "퇴비/흙"
    ProductCategory.SEEDLING -> "묘목"
}

fun InventoryTransactionType.displayName(): String = when (this) {
    InventoryTransactionType.INBOUND -> "입고"
    InventoryTransactionType.SALE -> "판매"
    InventoryTransactionType.OUTBOUND -> "출고"
    InventoryTransactionType.DISPOSAL -> "폐기"
    InventoryTransactionType.ADJUSTMENT -> "재고조정"
}

fun PaymentMethod.displayName(): String = when (this) {
    PaymentMethod.CASH -> "현금"
    PaymentMethod.CARD -> "카드"
    PaymentMethod.TRANSFER -> "계좌이체"
}
