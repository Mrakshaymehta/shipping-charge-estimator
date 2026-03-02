package com.jumbotail.shipping.service;

import com.jumbotail.shipping.dto.ShippingResponse;
import com.jumbotail.shipping.entity.*;
import com.jumbotail.shipping.factory.TransportFactory;
import com.jumbotail.shipping.repository.*;
import com.jumbotail.shipping.strategy.TransportStrategy;
import com.jumbotail.shipping.util.DistanceUtil;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ShippingService {

    private final SellerRepository sellerRepository;
    private final WarehouseRepository warehouseRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final TransportFactory transportFactory;

    public ShippingService(SellerRepository sellerRepository,
                           WarehouseRepository warehouseRepository,
                           CustomerRepository customerRepository,
                           ProductRepository productRepository,
                           TransportFactory transportFactory) {
        this.sellerRepository = sellerRepository;
        this.warehouseRepository = warehouseRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.transportFactory = transportFactory;
    }

    // 1  Find nearest warehouse
    public Warehouse findNearestWarehouse(Long sellerId) {

        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Seller not found"));

        List<Warehouse> warehouses = warehouseRepository.findAll();

        if (warehouses.isEmpty()) {
            throw new RuntimeException("No warehouse found");
        }

        return warehouses.stream()
                .min(Comparator.comparingDouble(w ->
                        DistanceUtil.calculateDistance(
                                seller.getLatitude(),
                                seller.getLongitude(),
                                w.getLatitude(),
                                w.getLongitude()
                        )
                ))
                .get();
    }

    // 2 Calculate shipping with structured response
    public ShippingResponse calculateShipping(Long sellerId,
                                              Long customerId,
                                              Long productId,
                                              String deliverySpeed) {

        if (!"standard".equalsIgnoreCase(deliverySpeed)
                && !"express".equalsIgnoreCase(deliverySpeed)) {
            throw new RuntimeException("Invalid delivery speed. Use 'standard' or 'express'");
        }

        Warehouse nearestWarehouse = findNearestWarehouse(sellerId);

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        double distance = DistanceUtil.calculateDistance(
                nearestWarehouse.getLatitude(),
                nearestWarehouse.getLongitude(),
                customer.getLatitude(),
                customer.getLongitude()
        );

        TransportStrategy strategy = transportFactory.getStrategy(distance);

        double baseCharge = strategy.calculate(distance, product.getWeight());

        double finalCharge = 10 + baseCharge; // base courier charge

        if ("express".equalsIgnoreCase(deliverySpeed)) {
            finalCharge += 1.2 * product.getWeight();
        }

        // Round to 2 decimal places
        finalCharge = Math.round(finalCharge * 100.0) / 100.0;

        return new ShippingResponse(finalCharge, nearestWarehouse);
    }
}