package com.flower.inventory.product.application.port.in;

import java.util.List;

public interface SearchProductsUseCase {
    List<ProductInfo> search(ProductSearchQuery query);
}
