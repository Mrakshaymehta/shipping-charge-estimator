package com.jumbotail.shipping.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.jumbotail.shipping.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
}