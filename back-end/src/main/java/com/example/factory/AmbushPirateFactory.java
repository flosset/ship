package com.example.factory;

import com.example.OceanMap;
import com.example.PirateShip;
import com.example.strategy.AmbushStrategy;

/**
 * Factory subclass that creates an ambush pirate ship.
 */
public class AmbushPirateFactory extends PirateShipFactory {

    @Override
    protected PirateShip createPirate(int x, int y, OceanMap map) {
        return new PirateShip(x, y, map, new AmbushStrategy());
    }
}
