package com.jumbotail.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jumbotail.shipping.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}