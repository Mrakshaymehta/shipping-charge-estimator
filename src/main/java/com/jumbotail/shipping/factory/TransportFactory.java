package com.jumbotail.shipping.factory;

import com.jumbotail.shipping.strategy.*;
import org.springframework.stereotype.Component;

@Component
public class TransportFactory {

    private final MiniVanStrategy miniVanStrategy;
    private final TruckStrategy truckStrategy;
    private final AeroplaneStrategy aeroplaneStrategy;

    public TransportFactory(MiniVanStrategy miniVanStrategy,
                            TruckStrategy truckStrategy,
                            AeroplaneStrategy aeroplaneStrategy) {
        this.miniVanStrategy = miniVanStrategy;
        this.truckStrategy = truckStrategy;
        this.aeroplaneStrategy = aeroplaneStrategy;
    }

    public TransportStrategy getStrategy(double distance) {

        if (distance <= 100) {
            return miniVanStrategy;
        } else if (distance <= 500) {
            return truckStrategy;
        } else {
            return aeroplaneStrategy;
        }
    }
}