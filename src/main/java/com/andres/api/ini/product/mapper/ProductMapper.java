package com.andres.api.ini.product.mapper;

import com.andres.api.ini.product.dto.ProductCreateRequest;
import com.andres.api.ini.product.dto.ProductResponse;
import com.andres.api.ini.product.dto.ProductUpdateRequest;
import com.andres.api.ini.product.entities.Product;
import java.math.BigDecimal;

public final class ProductMapper {

    private ProductMapper() {}

    public static ProductResponse toResponse(Product entity) {
        return new ProductResponse(
                entity.getId(),
                entity.getName(),
                entity.getPrice() // if entity still uses double
        );
    }

    public static Product toEntity(ProductCreateRequest req) {
        Product p = new Product();
        p.setName(req.name());
        p.setPrice(req.price().doubleValue());
        return p;
    }

    public static void apply(ProductUpdateRequest req, Product entity) {
        entity.setName(req.name());
        entity.setPrice(req.price().doubleValue());
    }
}