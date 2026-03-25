package com.flower.inventory.sale.adapter.in.api;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateSaleItemRequest(
        @NotBlank String barcode,
        @Min(1) int qty
) {
}
