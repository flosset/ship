package com.example.strategy;

import com.example.OceanMap;
import com.example.Ship;

/**
 * Ambush/Intercept strategy: predicts 3 cells ahead of Columbus's current heading
 * to cut off escape routes. Switches to direct pursuit when close.
 */
public class InterceptStrategy implements PirateMovementStrategy {
    private static final int LOOKAHEAD_STEPS = 3;
    private static final int DIRECT_CHASE_DISTANCE = 3;

    @Override
    public int[] computeNextMove(int pirateX, int pirateY, Ship ship, OceanMap map) {
        int dist = Math.abs(pirateX - ship.getX()) + Math.abs(pirateY - ship.getY());
        if (dist <= DIRECT_CHASE_DISTANCE) {
            return BfsChaseStrategy.bfsStepToward(pirateX, pirateY, ship.getX(), ship.getY(), map);
        }

        // Aim ahead of Columbus's last movement direction, clamping to open water.
        int aimX = ship.getX();
        int aimY = ship.getY();
        for (int step = 1; step <= LOOKAHEAD_STEPS; step++) {
            int candidateX = ship.getX() + ship.getLastDx() * step;
            int candidateY = ship.getY() + ship.getLastDy() * step;
            if (!map.isBlocked(candidateX, candidateY)) {
                aimX = candidateX;
                aimY = candidateY;
            } else {
                break;
            }
        }

        int[] next = BfsChaseStrategy.bfsStepToward(pirateX, pirateY, aimX, aimY, map);
        // If already standing on the intercept point, close in directly on the ship.
        if (next[0] == pirateX && next[1] == pirateY) {
            return BfsChaseStrategy.bfsStepToward(pirateX, pirateY, ship.getX(), ship.getY(), map);
        }
        return next;
    }

    @Override
    public String getName() {
        return "Intercept";
    }
}
