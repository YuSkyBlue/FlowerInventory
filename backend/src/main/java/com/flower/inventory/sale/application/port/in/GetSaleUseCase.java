package com.flower.inventory.sale.application.port.in;

public interface GetSaleUseCase {
    SaleDetail get(Long saleId);
}
