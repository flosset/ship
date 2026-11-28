package com.example.factory;

import java.util.List;
import com.example.OceanMap;
import com.example.PirateShip;
import com.example.strategy.PatrolAndChaseStrategy;

/**
 * Concrete Creator that spawns a Patrol & Guard pirate ship assigned to patrol waypoints.
 */
public class PatrolPirateFactory extends PirateShipFactory {
    private final List<int[]> waypoints;

    public PatrolPirateFactory(List<int[]> waypoints) {
        this.waypoints = waypoints;
    }

    @Override
    protected PirateShip createPirate(int x, int y, OceanMap map) {
        return new PirateShip(x, y, map, new PatrolAndChaseStrategy(waypoints));
    }
}
