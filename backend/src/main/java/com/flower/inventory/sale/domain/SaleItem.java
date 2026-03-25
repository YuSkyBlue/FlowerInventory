package com.flower.inventory.sale.domain;

import java.math.BigDecimal;

public class SaleItem {

    private final Long id;
    private final Long saleId;
    private final Long productId;
    private final String productNameSnapshot;
    private final String barcodeSnapshot;
    private final int qty;
    private final BigDecimal unitPrice;
    private final BigDecimal lineAmount;

    public SaleItem(Long id, Long saleId, Long productId, String productNameSnapshot, String barcodeSnapshot,
                    int qty, BigDecimal unitPrice, BigDecimal lineAmount) {
        this.id = id;
        this.saleId = saleId;
        this.productId = productId;
        this.productNameSnapshot = productNameSnapshot;
        this.barcodeSnapshot = barcodeSnapshot;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.lineAmount = lineAmount;
    }

    public static SaleItem create(Long saleId, Long productId, String productNameSnapshot, String barcodeSnapshot,
                                  int qty, BigDecimal unitPrice) {
        return new SaleItem(null, saleId, productId, productNameSnapshot, barcodeSnapshot, qty, unitPrice,
                unitPrice.multiply(BigDecimal.valueOf(qty)));
    }

    public SaleItem withSaleId(Long saleId) {
        return new SaleItem(id, saleId, productId, productNameSnapshot, barcodeSnapshot, qty, unitPrice, lineAmount);
    }

    public Long getId() { return id; }
    public Long getSaleId() { return saleId; }
    public Long getProductId() { return productId; }
    public String getProductNameSnapshot() { return productNameSnapshot; }
    public String getBarcodeSnapshot() { return barcodeSnapshot; }
    public int getQty() { return qty; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public BigDecimal getLineAmount() { return lineAmount; }
}
