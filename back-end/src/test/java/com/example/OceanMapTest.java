package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for OceanMap (Singleton pattern, grid bounds, islands, and BFS reachability).
 */
class OceanMapTest {
    private OceanMap oceanMap;

    @BeforeEach
    void setUp() {
        oceanMap = OceanMap.getInstance();
        oceanMap.reset(10, 0);
    }

    @Test
    void getInstanceReturnsSameSingleton() {
        OceanMap first = OceanMap.getInstance();
        OceanMap second = OceanMap.getInstance();
        assertSame(first, second, "OceanMap should always return the single shared instance");
    }

    @Test
    void defaultResetCreates20x20GridWith45Islands() {
        oceanMap.reset();
        assertEquals(OceanMap.DEFAULT_DIMENSION, oceanMap.getDimension());

        int islandCount = 0;
        boolean[][] grid = oceanMap.getMap();
        for (int x = 0; x < oceanMap.getDimension(); x++) {
            for (int y = 0; y < oceanMap.getDimension(); y++) {
                if (grid[x][y]) {
                    islandCount++;
                }
            }
        }
        assertEquals(OceanMap.DEFAULT_ISLAND_COUNT, islandCount);
    }

    @Test
    void outOfBoundsCellsAreBlocked() {
        assertTrue(oceanMap.isBlocked(-1, 0));
        assertTrue(oceanMap.isBlocked(0, -1));
        assertTrue(oceanMap.isBlocked(10, 5));
        assertTrue(oceanMap.isBlocked(5, 10));
        assertFalse(oceanMap.isBlocked(0, 0));
    }

    @Test
    void setCellMarksAndClearsIslands() {
        assertFalse(oceanMap.isBlocked(3, 4));
        oceanMap.setCell(3, 4, true);
        assertTrue(oceanMap.isBlocked(3, 4));

        oceanMap.setCell(3, 4, false);
        assertFalse(oceanMap.isBlocked(3, 4));

        // Out-of-bounds setCell should not throw
        assertDoesNotThrow(() -> oceanMap.setCell(-5, 99, true));
    }

    @Test
    void isReachableDetectsOpenAndWalledOffCells() {
        assertTrue(oceanMap.isReachable(0, 0, 9, 9));

        // Surround (0, 0) completely with islands
        oceanMap.setCell(1, 0, true);
        oceanMap.setCell(0, 1, true);
        assertFalse(oceanMap.isReachable(0, 0, 9, 9));
    }
}
