package com.jumbotail.shipping.dto;

import com.jumbotail.shipping.entity.Warehouse;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ShippingResponse {

    private double shippingCharge;
    private Warehouse nearestWarehouse;
}