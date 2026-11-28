package com.example;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.factory.ChaserPirateFactory;
import com.example.factory.InterceptorPirateFactory;
import com.example.factory.PatrolPirateFactory;
import com.example.strategy.BfsChaseStrategy;
import com.example.strategy.InterceptStrategy;

/**
 * Unit tests for PirateShip (Observer updates, Strategy pattern algorithms, and Factory Method).
 */
class PirateShipTest {
    private OceanMap oceanMap;

    @BeforeEach
    void setUp() {
        oceanMap = OceanMap.getInstance();
        oceanMap.reset(10, 0);
    }

    @Test
    void chaserPirateNavigatesAroundIslandWhenShipMoves() {
        Ship ship = new Ship(2, 0);
        // Place an island directly between pirate (0,0) and ship (3,0)
        oceanMap.setCell(1, 0, true);

        PirateShip pirate = new ChaserPirateFactory().spawnPirate(0, 0, oceanMap, ship);
        assertEquals("BFS Chase", pirate.getStrategyName());

        ship.moveEast(); // CC moves to (3, 0) and notifies observer pirate
        assertEquals(3, pirate.getTargetX());
        assertEquals(0, pirate.getTargetY());
        // Pirate cannot step into island (1, 0), so BFS detours south to (0, 1)
        assertEquals(0, pirate.getX());
        assertEquals(1, pirate.getY());
    }

    @Test
    void interceptorPirateAimsAheadOfShipHeading() {
        Ship ship = new Ship(4, 5);
        PirateShip pirate = new InterceptorPirateFactory().spawnPirate(7, 1, oceanMap, ship);
        assertEquals("Intercept", pirate.getStrategyName());

        // CC sails east -> InterceptStrategy predicts ahead at (8, 5)
        ship.moveEast(); // CC now at (5, 5) with heading (+1, 0)
        int distAfter = Math.abs(pirate.getX() - 8) + Math.abs(pirate.getY() - 5);
        int distBefore = Math.abs(7 - 8) + Math.abs(1 - 5);
        assertTrue(distAfter < distBefore, "Interceptor should move toward the predicted intercept cell");
    }

    @Test
    void patrolPirateFollowsWaypointsWhenShipIsFar() {
        Ship ship = new Ship(0, 0);
        List<int[]> waypoints = List.of(new int[] { 9, 9 }, new int[] { 7, 9 });
        PirateShip pirate = new PatrolPirateFactory(waypoints).spawnPirate(8, 9, oceanMap, ship);
        assertEquals("Patrol & Guard", pirate.getStrategyName());

        ship.moveEast(); // CC at (1, 0), far outside detection radius
        // Pirate should step toward first waypoint (9, 9) instead of chasing CC
        assertEquals(9, pirate.getX());
        assertEquals(9, pirate.getY());
    }

    @Test
    void strategyCanBeSwappedDynamicallyAtRuntime() {
        PirateShip pirate = new PirateShip(0, 0, oceanMap, new BfsChaseStrategy());
        assertEquals("BFS Chase", pirate.getStrategyName());

        pirate.setMovementStrategy(new InterceptStrategy());
        assertEquals("Intercept", pirate.getStrategyName());
    }
}
