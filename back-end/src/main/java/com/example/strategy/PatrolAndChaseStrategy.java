package com.example.strategy;

import java.util.List;
import com.example.OceanMap;
import com.example.Ship;

/**
 * Guard/Patrol strategy: patrols a set of waypoints (e.g., around the treasure)
 * while Columbus is far away, and aggressively chases once Columbus enters
 * its detection radius.
 */
public class PatrolAndChaseStrategy implements PirateMovementStrategy {
    private static final int DETECTION_RADIUS = 7;

    private final List<int[]> waypoints;
    private int currentWaypointIndex = 0;

    public PatrolAndChaseStrategy(List<int[]> waypoints) {
        this.waypoints = waypoints;
    }

    @Override
    public int[] computeNextMove(int pirateX, int pirateY, Ship ship, OceanMap map) {
        int distanceToShip = Math.abs(pirateX - ship.getX()) + Math.abs(pirateY - ship.getY());
        if (distanceToShip <= DETECTION_RADIUS || waypoints.isEmpty()) {
            return BfsChaseStrategy.bfsStepToward(pirateX, pirateY, ship.getX(), ship.getY(), map);
        }

        int[] waypoint = waypoints.get(currentWaypointIndex);
        if (pirateX == waypoint[0] && pirateY == waypoint[1]) {
            currentWaypointIndex = (currentWaypointIndex + 1) % waypoints.size();
            waypoint = waypoints.get(currentWaypointIndex);
        }

        return BfsChaseStrategy.bfsStepToward(pirateX, pirateY, waypoint[0], waypoint[1], map);
    }

    @Override
    public String getName() {
        return "Patrol & Guard";
    }
}
