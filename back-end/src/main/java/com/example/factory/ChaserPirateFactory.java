package com.example.factory;

import com.example.OceanMap;
import com.example.PirateShip;
import com.example.strategy.BfsChaseStrategy;

/**
 * Concrete Creator that spawns a BFS Chaser pirate ship.
 */
public class ChaserPirateFactory extends PirateShipFactory {

    @Override
    protected PirateShip createPirate(int x, int y, OceanMap map) {
        return new PirateShip(x, y, map, new BfsChaseStrategy());
    }
}
