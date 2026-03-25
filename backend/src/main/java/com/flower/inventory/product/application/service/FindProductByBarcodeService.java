package com.flower.inventory.product.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.product.application.port.in.FindProductByBarcodeUseCase;
import com.flower.inventory.product.application.port.in.ProductInfo;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class FindProductByBarcodeService implements FindProductByBarcodeUseCase {

    private final LoadProductPort loadProductPort;

    public FindProductByBarcodeService(LoadProductPort loadProductPort) {
        this.loadProductPort = loadProductPort;
    }

    @Override
    public ProductInfo findByBarcode(String barcode) {
        return loadProductPort.loadByBarcode(barcode)
                .map(ProductInfo::from)
                .orElseThrow(() -> new NotFoundException("Product not found for barcode: " + barcode));
    }
}
