package com.flower.inventory.sale.adapter.in.api;

import com.flower.inventory.sale.application.port.in.CreateSaleCommand;
import com.flower.inventory.sale.application.port.in.CreateSaleItemCommand;
import com.flower.inventory.sale.domain.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

public record CreateSaleRequest(
        @NotEmpty List<@Valid CreateSaleItemRequest> items,
        BigDecimal discountAmount,
        @NotNull PaymentMethod paymentMethod,
        String createdBy
) {
    public CreateSaleCommand toCommand() {
        List<CreateSaleItemCommand> commands = items.stream()
                .map(item -> new CreateSaleItemCommand(item.barcode(), item.qty()))
                .toList();
        return new CreateSaleCommand(commands, discountAmount, paymentMethod, createdBy);
    }
}
