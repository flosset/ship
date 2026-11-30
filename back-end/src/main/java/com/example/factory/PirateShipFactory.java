package com.example.factory;

import com.example.OceanMap;
import com.example.PirateShip;
import com.example.Ship;

/**
 * Abstract Creator
 */
public abstract class PirateShipFactory {

    protected abstract PirateShip createPirate(int x, int y, OceanMap map);

    public PirateShip spawnPirate(int x, int y, OceanMap map, Ship targetShip) {
        PirateShip pirate = createPirate(x, y, map);
        targetShip.addObserver(pirate);
        return pirate;
    }
}
