package com.flower.inventory.product.application.service;

import com.flower.inventory.product.application.port.in.ProductInfo;
import com.flower.inventory.product.application.port.in.RegisterProductCommand;
import com.flower.inventory.product.application.port.in.RegisterProductUseCase;
import com.flower.inventory.product.application.port.out.GenerateProductCodePort;
import com.flower.inventory.product.application.port.out.SaveProductPort;
import com.flower.inventory.product.domain.Product;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RegisterProductService implements RegisterProductUseCase {

    private final SaveProductPort saveProductPort;
    private final GenerateProductCodePort generateProductCodePort;

    public RegisterProductService(SaveProductPort saveProductPort,
                                  GenerateProductCodePort generateProductCodePort) {
        this.saveProductPort = saveProductPort;
        this.generateProductCodePort = generateProductCodePort;
    }

    @Override
    public ProductInfo register(RegisterProductCommand command) {
        String productCode = generateProductCodePort.nextProductCode(command.category());
        Product product = Product.create(
                productCode,
                productCode,
                command.name(),
                command.category(),
                command.purchasePrice(),
                command.salePrice(),
                command.unit(),
                command.description()
        );
        return ProductInfo.from(saveProductPort.save(product));
    }
}
