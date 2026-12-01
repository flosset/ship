package com.example.factory;

import java.util.List;
import com.example.OceanMap;
import com.example.PirateShip;
import com.example.strategy.GuardStrategy;

/**
 * Factory subclass that creates a treasure guard pirate ship with patrol waypoints.
 */
public class GuardPirateFactory extends PirateShipFactory {
    private final List<int[]> waypoints;

    public GuardPirateFactory(List<int[]> waypoints) {
        this.waypoints = waypoints;
    }

    @Override
    protected PirateShip createPirate(int x, int y, OceanMap map) {
        return new PirateShip(x, y, map, new GuardStrategy(waypoints));
    }
}
