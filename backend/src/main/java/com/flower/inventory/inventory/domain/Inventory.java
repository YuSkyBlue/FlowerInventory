package com.flower.inventory.inventory.domain;

import com.flower.inventory.common.exception.BadRequestException;

import java.time.LocalDateTime;

public class Inventory {

    private final Long id;
    private final Long productId;
    private final int currentQty;
    private final LocalDateTime updatedAt;
    private final Long version;

    public Inventory(Long id, Long productId, int currentQty, LocalDateTime updatedAt, Long version) {
        this.id = id;
        this.productId = productId;
        this.currentQty = currentQty;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    public static Inventory initialize(Long productId) {
        return new Inventory(null, productId, 0, LocalDateTime.now(), 0L);
    }

    public Inventory receive(int qty) {
        if (qty <= 0) throw new BadRequestException("Inbound quantity must be positive");
        return new Inventory(id, productId, currentQty + qty, LocalDateTime.now(), version + 1);
    }

    public Inventory release(int qty) {
        if (qty <= 0) throw new BadRequestException("Outbound quantity must be positive");
        if (currentQty < qty) throw new BadRequestException("Insufficient stock");
        return new Inventory(id, productId, currentQty - qty, LocalDateTime.now(), version + 1);
    }

    public Inventory adjustTo(int qty) {
        if (qty < 0) throw new BadRequestException("Adjusted quantity cannot be negative");
        return new Inventory(id, productId, qty, LocalDateTime.now(), version + 1);
    }

    public Long getId() { return id; }
    public Long getProductId() { return productId; }
    public int getCurrentQty() { return currentQty; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public Long getVersion() { return version; }
}
