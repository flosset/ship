package com.example;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Random;

/**
 * Singleton representing the single shared ocean grid of water and islands.
 * Ensures all game entities (Ship, PirateShips, SeaMonsters) reference the
 * exact same map instance.
 */
public class OceanMap {
    public static final int DEFAULT_DIMENSION = 20;
    public static final int DEFAULT_ISLAND_COUNT = 45;

    private static OceanMap instance;

    private int dimension;
    private boolean[][] myGrid;

    private OceanMap(int dimension, int islandCount) {
        reset(dimension, islandCount);
    }

    /**
     * Returns the single shared OceanMap instance, creating it lazily if needed.
     */
    public static synchronized OceanMap getInstance() {
        if (instance == null) {
            instance = new OceanMap(DEFAULT_DIMENSION, DEFAULT_ISLAND_COUNT);
        }
        return instance;
    }

    /**
     * Resets the shared ocean map with default dimensions and a fresh random island layout.
     */
    public void reset() {
        reset(DEFAULT_DIMENSION, DEFAULT_ISLAND_COUNT);
    }

    /**
     * Resets the shared ocean map with custom dimensions and island count.
     */
    public void reset(int dimension, int islandCount) {
        this.dimension = dimension;
        this.myGrid = new boolean[dimension][dimension];
        placeRandomIslands(islandCount);
    }

    public boolean[][] getMap() {
        return myGrid;
    }

    public int getDimension() {
        return dimension;
    }

    public void setCell(int x, int y, boolean occupied) {
        if (x >= 0 && x < dimension && y >= 0 && y < dimension) {
            myGrid[x][y] = occupied;
        }
    }

    public boolean isBlocked(int x, int y) {
        if (x < 0 || x >= dimension || y < 0 || y >= dimension) {
            return true;
        }
        return myGrid[x][y];
    }

    /**
     * Checks via BFS whether (targetX, targetY) is reachable over water from (startX, startY).
     */
    public boolean isReachable(int startX, int startY, int targetX, int targetY) {
        if (isBlocked(startX, startY) || isBlocked(targetX, targetY)) {
            return false;
        }
        boolean[][] visited = new boolean[dimension][dimension];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] { startX, startY });
        visited[startX][startY] = true;
        int[][] directions = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

        while (!queue.isEmpty()) {
            int[] curr = queue.remove();
            if (curr[0] == targetX && curr[1] == targetY) {
                return true;
            }
            for (int[] dir : directions) {
                int nx = curr[0] + dir[0];
                int ny = curr[1] + dir[1];
                if (!isBlocked(nx, ny) && !visited[nx][ny]) {
                    visited[nx][ny] = true;
                    queue.add(new int[] { nx, ny });
                }
            }
        }
        return false;
    }

    private void placeRandomIslands(int islandCount) {
        Random random = new Random();
        int maxIslands = Math.min(islandCount, dimension * dimension - 1);
        int placed = 0;

        while (placed < maxIslands) {
            int x = random.nextInt(dimension);
            int y = random.nextInt(dimension);

            if (!myGrid[x][y]) {
                myGrid[x][y] = true;
                placed++;
            }
        }
    }
}
