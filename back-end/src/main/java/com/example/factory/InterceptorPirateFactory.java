package com.example.factory;

import com.example.OceanMap;
import com.example.PirateShip;
import com.example.strategy.InterceptStrategy;

/**
 * Concrete Creator that spawns an Interceptor/Ambush pirate ship.
 */
public class InterceptorPirateFactory extends PirateShipFactory {

    @Override
    protected PirateShip createPirate(int x, int y, OceanMap map) {
        return new PirateShip(x, y, map, new InterceptStrategy());
    }
}
