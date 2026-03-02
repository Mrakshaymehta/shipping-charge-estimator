package com.jumbotail.shipping.controller;

import com.jumbotail.shipping.dto.ShippingRequest;
import com.jumbotail.shipping.dto.ShippingResponse;
import com.jumbotail.shipping.entity.Warehouse;
import com.jumbotail.shipping.service.ShippingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ShippingController {

    private final ShippingService shippingService;

    public ShippingController(ShippingService shippingService) {
        this.shippingService = shippingService;
    }


    @GetMapping("/warehouse/nearest")
    public ResponseEntity<Warehouse> getNearestWarehouse(
            @RequestParam Long sellerId) {

        Warehouse warehouse = shippingService.findNearestWarehouse(sellerId);
        return ResponseEntity.ok(warehouse);
    }


    @GetMapping("/shipping-charge")
    public ResponseEntity<ShippingResponse> getShippingCharge(
            @RequestParam Long sellerId,
            @RequestParam Long customerId,
            @RequestParam Long productId,
            @RequestParam String deliverySpeed) {

        ShippingResponse response = shippingService.calculateShipping(
                sellerId, customerId, productId, deliverySpeed);

        return ResponseEntity.ok(response);
    }


    @PostMapping("/shipping-charge/calculate")
    public ResponseEntity<ShippingResponse> calculateShipping(
            @RequestBody ShippingRequest request) {

        ShippingResponse response = shippingService.calculateShipping(
                request.getSellerId(),
                request.getCustomerId(),
                request.getProductId(),
                request.getDeliverySpeed());

        return ResponseEntity.ok(response);
    }
}