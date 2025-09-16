package com.andres.api.ini.product.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.andres.api.ini.product.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
