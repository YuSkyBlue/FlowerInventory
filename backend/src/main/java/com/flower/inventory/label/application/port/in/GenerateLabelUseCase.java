package com.flower.inventory.label.application.port.in;

public interface GenerateLabelUseCase {
    LabelDataInfo generate(Long productId, Integer printCount);
}
