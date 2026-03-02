package com.jumbotail.shipping.strategy;

import org.springframework.stereotype.Component;

@Component
public class TruckStrategy implements TransportStrategy {

    @Override
    public double calculate(double distance, double weight) {
        return distance * 2 * weight;
    }
}