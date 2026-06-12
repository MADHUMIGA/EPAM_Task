package com.epam.inventory.client;

import com.epam.inventory.model.ProductResponse;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class ProductFeignClientFallback implements ProductFeignClient {

    @Override
    public ProductResponse getProductById(Long id) {
        return new ProductResponse(id, "Unavailable", "Product service is currently unavailable", 0.0);
    }

    @Override
    public List<ProductResponse> getAllProducts() {
        return Collections.emptyList();
    }
}
