package com.flower.inventory.label.adapter.in.api;

import com.flower.inventory.label.application.port.in.RecordLabelPrintCommand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RecordLabelPrintRequest(
        @NotNull Long productId,
        @NotBlank String labelType,
        @Min(1) int printedCount,
        String printedBy
) {
    public RecordLabelPrintCommand toCommand() {
        return new RecordLabelPrintCommand(productId, labelType, printedCount, printedBy);
    }
}
