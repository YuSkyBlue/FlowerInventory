package com.flower.inventory.product.adapter.in.api;

import com.flower.inventory.product.application.port.in.FindProductByBarcodeUseCase;
import com.flower.inventory.product.application.port.in.ProductSearchQuery;
import com.flower.inventory.product.application.port.in.RegisterProductUseCase;
import com.flower.inventory.product.application.port.in.SearchProductsUseCase;
import com.flower.inventory.product.domain.ProductCategory;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductApiController {

    private final RegisterProductUseCase registerProductUseCase;
    private final FindProductByBarcodeUseCase findProductByBarcodeUseCase;
    private final SearchProductsUseCase searchProductsUseCase;

    public ProductApiController(RegisterProductUseCase registerProductUseCase,
                                FindProductByBarcodeUseCase findProductByBarcodeUseCase,
                                SearchProductsUseCase searchProductsUseCase) {
        this.registerProductUseCase = registerProductUseCase;
        this.findProductByBarcodeUseCase = findProductByBarcodeUseCase;
        this.searchProductsUseCase = searchProductsUseCase;
    }

    @PostMapping
    public ProductResponse register(@RequestBody @Valid RegisterProductRequest request) {
        return ProductResponse.from(registerProductUseCase.register(request.toCommand()));
    }

    @GetMapping("/barcode/{barcode}")
    public ProductResponse getByBarcode(@PathVariable String barcode) {
        return ProductResponse.from(findProductByBarcodeUseCase.findByBarcode(barcode));
    }

    @GetMapping
    public List<ProductResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) ProductCategory category
    ) {
        return searchProductsUseCase.search(new ProductSearchQuery(keyword, category))
                .stream()
                .map(ProductResponse::from)
                .toList();
    }
}
