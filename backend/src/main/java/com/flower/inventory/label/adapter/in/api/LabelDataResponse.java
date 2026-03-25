package com.flower.inventory.label.adapter.in.api;

import com.flower.inventory.label.application.port.in.LabelDataInfo;

import java.math.BigDecimal;

public record LabelDataResponse(Long productId, String productCode, String barcode, String name, BigDecimal salePrice, int printCount) {
    public static LabelDataResponse from(LabelDataInfo info) {
        return new LabelDataResponse(info.productId(), info.productCode(), info.barcode(), info.name(), info.salePrice(), info.printCount());
    }
}
