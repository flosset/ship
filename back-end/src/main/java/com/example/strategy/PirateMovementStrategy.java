package com.example.strategy;

import com.example.OceanMap;
import com.example.Ship;

/**
 * Strategy interface for interchangeable pirate ship movement algorithms.
 */
public interface PirateMovementStrategy {
    /**
     * Computes the next (x, y) position for a pirate ship.
     *
     * @param pirateX current pirate x-coordinate
     * @param pirateY current pirate y-coordinate
     * @param ship    Christopher Columbus's ship
     * @param map     the ocean map
     * @return a 2-element array {nextX, nextY}
     */
    int[] computeNextMove(int pirateX, int pirateY, Ship ship, OceanMap map);

    /**
     * Human-readable name of this strategy (useful for UI and debugging).
     */
    String getName();
}
