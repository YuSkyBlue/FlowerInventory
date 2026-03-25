package com.flower.inventory.sale.application.service;

import com.flower.inventory.common.exception.NotFoundException;
import com.flower.inventory.sale.application.port.in.GetSaleUseCase;
import com.flower.inventory.sale.application.port.in.SaleDetail;
import com.flower.inventory.sale.application.port.out.LoadSalePort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class GetSaleService implements GetSaleUseCase {

    private final LoadSalePort loadSalePort;

    public GetSaleService(LoadSalePort loadSalePort) {
        this.loadSalePort = loadSalePort;
    }

    @Override
    public SaleDetail get(Long saleId) {
        return loadSalePort.loadDetailById(saleId)
                .orElseThrow(() -> new NotFoundException("Sale not found: " + saleId));
    }
}
