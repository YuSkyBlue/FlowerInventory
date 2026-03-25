package com.flower.inventory.sale.application.port.in;

public interface CreateSaleUseCase {
    SaleResult create(CreateSaleCommand command);
}
