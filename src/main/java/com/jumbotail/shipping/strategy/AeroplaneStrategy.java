package com.jumbotail.shipping.strategy;

import org.springframework.stereotype.Component;

@Component
public class AeroplaneStrategy implements TransportStrategy {

    @Override
    public double calculate(double distance, double weight) {
        return distance * 1 * weight;
    }
}