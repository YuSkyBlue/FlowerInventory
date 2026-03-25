package com.flower.inventory.product.application.port.in;

public interface RegisterProductUseCase {
    ProductInfo register(RegisterProductCommand command);
}
