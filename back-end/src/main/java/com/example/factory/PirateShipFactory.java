package com.example.factory;

import com.example.OceanMap;
import com.example.PirateShip;
import com.example.Ship;

/**
 * Abstract Creator in the Factory Method pattern for instantiating pirate ships.
 * Subclasses decide which concrete PirateShip configuration (strategy) to create.
 */
public abstract class PirateShipFactory {

    /**
     * Factory method implemented by concrete subclasses to create a specific pirate type.
     */
    protected abstract PirateShip createPirate(int x, int y, OceanMap map);

    /**
     * Creates a pirate ship via the factory method and registers it as an Observer of CC's Ship.
     */
    public PirateShip spawnPirate(int x, int y, OceanMap map, Ship targetShip) {
        PirateShip pirate = createPirate(x, y, map);
        targetShip.addObserver(pirate);
        return pirate;
    }
}
