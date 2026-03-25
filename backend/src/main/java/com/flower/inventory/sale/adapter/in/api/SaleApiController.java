package com.flower.inventory.sale.adapter.in.api;

import com.flower.inventory.sale.application.port.in.CreateSaleUseCase;
import com.flower.inventory.sale.application.port.in.GetSaleUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sales")
public class SaleApiController {

    private final CreateSaleUseCase createSaleUseCase;
    private final GetSaleUseCase getSaleUseCase;

    public SaleApiController(CreateSaleUseCase createSaleUseCase, GetSaleUseCase getSaleUseCase) {
        this.createSaleUseCase = createSaleUseCase;
        this.getSaleUseCase = getSaleUseCase;
    }

    @PostMapping
    public SaleResultResponse create(@RequestBody @Valid CreateSaleRequest request) {
        return SaleResultResponse.from(createSaleUseCase.create(request.toCommand()));
    }

    @GetMapping("/{saleId}")
    public SaleDetailResponse get(@PathVariable Long saleId) {
        return SaleDetailResponse.from(getSaleUseCase.get(saleId));
    }
}
