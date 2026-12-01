package com.example;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.example.factory.AmbushPirateFactory;
import com.example.factory.ChaserPirateFactory;
import com.example.factory.GuardPirateFactory;
import com.example.strategy.AmbushStrategy;
import com.example.strategy.BfsChaseStrategy;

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

        ship.moveEast(); // ship moves to (3, 0) and notifies observer pirate
        assertEquals(3, pirate.getTargetX());
        assertEquals(0, pirate.getTargetY());
        // Pirate cannot step into island (1, 0), so BFS detours south to (0, 1)
        assertEquals(0, pirate.getX());
        assertEquals(1, pirate.getY());
    }

    @Test
    void ambushPirateAimsAheadOfShipHeading() {
        Ship ship = new Ship(4, 5);
        PirateShip pirate = new AmbushPirateFactory().spawnPirate(7, 1, oceanMap, ship);
        assertEquals("Ambush", pirate.getStrategyName());

        // ship sails east -> so AmbushStrategy predicts ahead at (8, 5)
        ship.moveEast(); // ship now at (5, 5) with heading (+1, 0)
        int distAfter = Math.abs(pirate.getX() - 8) + Math.abs(pirate.getY() - 5);
        int distBefore = Math.abs(7 - 8) + Math.abs(1 - 5);
        assertTrue(distAfter < distBefore, "Ambush pirate should move toward the predicted ambush cell");
    }

    @Test
    void guardPiratePatrolsWaypointsWhenShipIsFar() {
        Ship ship = new Ship(0, 0);
        List<int[]> waypoints = List.of(new int[] { 9, 9 }, new int[] { 7, 9 });
        PirateShip pirate = new GuardPirateFactory(waypoints).spawnPirate(8, 9, oceanMap, ship);
        assertEquals("Treasure Guard", pirate.getStrategyName());

        ship.moveEast(); // ship at (1, 0), far outside detection radius
        // Pirate should step toward first waypoint (9, 9) instead of chasing ship
        assertEquals(9, pirate.getX());
        assertEquals(9, pirate.getY());
    }

    @Test
    void strategyCanBeSwappedDynamicallyAtRuntime() {
        PirateShip pirate = new PirateShip(0, 0, oceanMap, new BfsChaseStrategy());
        assertEquals("BFS Chase", pirate.getStrategyName());

        pirate.setMovementStrategy(new AmbushStrategy());
        assertEquals("Ambush", pirate.getStrategyName());
    }
}
