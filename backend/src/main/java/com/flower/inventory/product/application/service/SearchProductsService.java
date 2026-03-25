package com.flower.inventory.product.application.service;

import com.flower.inventory.product.application.port.in.ProductInfo;
import com.flower.inventory.product.application.port.in.ProductSearchQuery;
import com.flower.inventory.product.application.port.in.SearchProductsUseCase;
import com.flower.inventory.product.application.port.out.LoadProductPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class SearchProductsService implements SearchProductsUseCase {

    private final LoadProductPort loadProductPort;

    public SearchProductsService(LoadProductPort loadProductPort) {
        this.loadProductPort = loadProductPort;
    }

    @Override
    public List<ProductInfo> search(ProductSearchQuery query) {
        return loadProductPort.search(query.keyword(), query.category())
                .stream()
                .map(ProductInfo::from)
                .toList();
    }
}
