package com.jumbotail.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jumbotail.shipping.entity.Seller;

public interface SellerRepository extends JpaRepository<Seller, Long> {
}