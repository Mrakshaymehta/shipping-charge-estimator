package com.jumbotail.shipping.strategy;

public interface TransportStrategy {
    double calculate(double distance, double weight);
}