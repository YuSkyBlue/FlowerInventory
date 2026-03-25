package com.flower.inventory.sale.application.port.in;

public record CreateSaleItemCommand(String barcode, int qty) {
}
