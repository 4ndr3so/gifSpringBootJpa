package com.andres.api.ini.product.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.andres.api.ini.product.dto.ProductResponse;
import com.andres.api.ini.product.entities.Product;

public interface ProductService {

    List<ProductResponse> getAllProducts();
    Optional<Product> getProductById(Long id);
    Product saveProduct(Product product);
    void deleteProduct(Long id);
    Page<ProductResponse> list(Pageable pageable);
}
