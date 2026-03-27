package com.flower.inventory.sale.application.service;

import com.flower.inventory.common.exception.BadRequestException;
import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.inventory.application.port.out.LoadInventoryPort;
import com.flower.inventory.inventory.application.port.out.SaveInventoryPort;
import com.flower.inventory.inventory.application.port.out.SaveInventoryTransactionPort;
import com.flower.inventory.inventory.domain.Inventory;
import com.flower.inventory.inventory.domain.InventoryTransaction;
import com.flower.inventory.inventory.domain.InventoryTransactionType;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import com.flower.inventory.product.domain.Product;
import com.flower.inventory.sale.application.port.in.CreateSaleCommand;
import com.flower.inventory.sale.application.port.in.CreateSaleUseCase;
import com.flower.inventory.sale.application.port.in.SaleResult;
import com.flower.inventory.sale.application.port.out.GenerateSaleNoPort;
import com.flower.inventory.sale.application.port.out.SaveSaleItemPort;
import com.flower.inventory.sale.application.port.out.SaveSalePort;
import com.flower.inventory.sale.domain.Sale;
import com.flower.inventory.sale.domain.SaleItem;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CreateSaleService implements CreateSaleUseCase {

    private final LoadProductPort loadProductPort;
    private final LoadInventoryPort loadInventoryPort;
    private final SaveInventoryPort saveInventoryPort;
    private final SaveInventoryTransactionPort saveInventoryTransactionPort;
    private final SaveSalePort saveSalePort;
    private final SaveSaleItemPort saveSaleItemPort;
    private final GenerateSaleNoPort generateSaleNoPort;

    public CreateSaleService(LoadProductPort loadProductPort,
                             LoadInventoryPort loadInventoryPort,
                             SaveInventoryPort saveInventoryPort,
                             SaveInventoryTransactionPort saveInventoryTransactionPort,
                             SaveSalePort saveSalePort,
                             SaveSaleItemPort saveSaleItemPort,
                             GenerateSaleNoPort generateSaleNoPort) {
        this.loadProductPort = loadProductPort;
        this.loadInventoryPort = loadInventoryPort;
        this.saveInventoryPort = saveInventoryPort;
        this.saveInventoryTransactionPort = saveInventoryTransactionPort;
        this.saveSalePort = saveSalePort;
        this.saveSaleItemPort = saveSaleItemPort;
        this.generateSaleNoPort = generateSaleNoPort;
    }

    @Override
    public SaleResult create(CreateSaleCommand command) {
        if (command.items() == null || command.items().isEmpty()) {
            throw new BadRequestException("Sale items must not be empty");
        }
        BigDecimal subtotal = BigDecimal.ZERO;
        List<SaleItem> items = new ArrayList<>();

        for (var itemCommand : command.items()) {
            Product product = loadProductPort.loadByBarcode(itemCommand.barcode())
                    .orElseThrow(() -> new NotFoundException("Product not found for barcode: " + itemCommand.barcode()));
            Inventory before = loadInventoryPort.loadInventoryByProductId(product.getId())
                    .orElse(Inventory.initialize(product.getId()));
            Inventory after = saveInventoryPort.save(before.release(itemCommand.qty()));
            saveInventoryTransactionPort.save(
                    InventoryTransaction.create(product.getId(), InventoryTransactionType.SALE, itemCommand.qty(),
                            before.getCurrentQty(), after.getCurrentQty(), "Sale completed", "SALE", null, command.createdBy())
            );
            SaleItem saleItem = SaleItem.create(null, product.getId(), product.getName(), product.getBarcode(), itemCommand.qty(), product.getSalePrice());
            items.add(saleItem);
            subtotal = subtotal.add(saleItem.getLineAmount());
        }

        BigDecimal discount = command.discountAmount() == null ? BigDecimal.ZERO : command.discountAmount();
        if (discount.compareTo(subtotal) > 0) {
            throw new BadRequestException("Discount cannot exceed subtotal");
        }

        Sale sale = saveSalePort.save(Sale.create(generateSaleNoPort.nextSaleNo(), subtotal, discount, command.paymentMethod(), command.createdBy()));
        saveSaleItemPort.saveAll(items.stream().map(item -> item.withSaleId(sale.getId())).toList());

        return new SaleResult(sale.getId(), sale.getSaleNo(), sale.getSubtotalAmount(), sale.getDiscountAmount(), sale.getFinalAmount(), sale.getCreatedAt());
    }
}
