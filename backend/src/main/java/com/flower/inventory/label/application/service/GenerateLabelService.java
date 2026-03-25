package com.flower.inventory.label.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.label.application.port.in.GenerateLabelUseCase;
import com.flower.inventory.label.application.port.in.LabelDataInfo;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class GenerateLabelService implements GenerateLabelUseCase {

    private final LoadProductPort loadProductPort;

    public GenerateLabelService(LoadProductPort loadProductPort) {
        this.loadProductPort = loadProductPort;
    }

    @Override
    public LabelDataInfo generate(Long productId, Integer printCount) {
        var product = loadProductPort.loadById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found: " + productId));
        return new LabelDataInfo(product.getId(), product.getProductCode(), product.getBarcode(), product.getName(), product.getSalePrice(),
                printCount == null || printCount < 1 ? 1 : printCount);
    }
}
