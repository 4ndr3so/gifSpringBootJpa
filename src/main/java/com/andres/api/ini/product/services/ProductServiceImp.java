package com.andres.api.ini.product.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.andres.api.ini.product.dto.ProductResponse;
import com.andres.api.ini.product.entities.Product;
import com.andres.api.ini.product.mapper.ProductMapper;
import com.andres.api.ini.product.repositories.ProductRepository;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired
    private ProductRepository productRepository;


    @Override
    @Transactional
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    @Transactional
    public List<ProductResponse> getAllProducts() {
        // TODO Auto-generated method stub
         return ((List<Product>) productRepository.findAll())
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> getProductById(Long id) {
        // TODO Auto-generated method stub
        return productRepository.findById(id);
    }

    @Override
    @Transactional
    public Product saveProduct(Product product) {
        // TODO Auto-generated method stub
        return productRepository.save(product);
    }

    @Transactional
    public Product updateProduct(Long id, Product product) {
        // Check if the product with the given ID exists
        Optional<Product> existingProductOpt = productRepository.findById(id);
        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();
            // Update the fields of the existing product
            existingProduct.setName(product.getName());
            existingProduct.setPrice(product.getPrice());
            // Save the updated product back to the repository
            return productRepository.save(existingProduct);
        } else {
            // Handle the case where the product does not exist (e.g., throw an exception)
            throw new RuntimeException("Product not found with id: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> list(Pageable pageable) {
        return productRepository.findAll(pageable).map(ProductMapper::toResponse);
    }   

}
