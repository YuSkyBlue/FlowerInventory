package com.flower.inventory.sale.application.port.in;

import com.flower.inventory.sale.domain.PaymentMethod;

import java.math.BigDecimal;
import java.util.List;

public record CreateSaleCommand(
        List<CreateSaleItemCommand> items,
        BigDecimal discountAmount,
        PaymentMethod paymentMethod,
        String createdBy
) {
}
