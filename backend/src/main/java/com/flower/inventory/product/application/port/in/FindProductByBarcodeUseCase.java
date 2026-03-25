package com.flower.inventory.product.application.port.in;

public interface FindProductByBarcodeUseCase {
    ProductInfo findByBarcode(String barcode);
}
