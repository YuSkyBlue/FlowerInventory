package com.flower.inventory.label.domain;

import java.time.LocalDateTime;

public class LabelPrintHistory {

    private final Long id;
    private final Long productId;
    private final String labelType;
    private final int printedCount;
    private final String printedBy;
    private final LocalDateTime printedAt;

    public LabelPrintHistory(Long id, Long productId, String labelType, int printedCount, String printedBy, LocalDateTime printedAt) {
        this.id = id;
        this.productId = productId;
        this.labelType = labelType;
        this.printedCount = printedCount;
        this.printedBy = printedBy;
        this.printedAt = printedAt;
    }

    public static LabelPrintHistory create(Long productId, String labelType, int printedCount, String printedBy) {
        return new LabelPrintHistory(null, productId, labelType, printedCount, printedBy, LocalDateTime.now());
    }

    public Long getId() { return id; }
    public Long getProductId() { return productId; }
    public String getLabelType() { return labelType; }
    public int getPrintedCount() { return printedCount; }
    public String getPrintedBy() { return printedBy; }
    public LocalDateTime getPrintedAt() { return printedAt; }
}
