package com.flower.inventory.label.application.port.in;

public record RecordLabelPrintCommand(Long productId, String labelType, int printedCount, String printedBy) {
}
