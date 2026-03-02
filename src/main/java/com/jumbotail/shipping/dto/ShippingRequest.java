package com.jumbotail.shipping.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShippingRequest {

    @NotNull
    private Long sellerId;

    @NotNull
    private Long customerId;

    @NotNull
    private Long productId;

    @NotNull
    private String deliverySpeed;
}