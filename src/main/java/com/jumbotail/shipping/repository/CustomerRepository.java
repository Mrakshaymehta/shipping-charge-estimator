package com.jumbotail.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jumbotail.shipping.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}