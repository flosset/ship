package com.example.strategy;

import java.util.ArrayDeque;
import java.util.Queue;
import com.example.OceanMap;
import com.example.Ship;

/**
 * Smart Breadth-First Search (BFS) shortest-path chasing strategy.
 * Navigates around islands to close the distance to Columbus's ship.
 */
public class BfsChaseStrategy implements PirateMovementStrategy {

    @Override
    public int[] computeNextMove(int pirateX, int pirateY, Ship ship, OceanMap map) {
        return bfsStepToward(pirateX, pirateY, ship.getX(), ship.getY(), map);
    }

    @Override
    public String getName() {
        return "BFS Chase";
    }

    /**
     * Shared BFS helper that returns the first step along a shortest path
     * from (startX, startY) to (targetX, targetY) avoiding islands.
     */
    public static int[] bfsStepToward(int startX, int startY, int targetX, int targetY, OceanMap map) {
        if (startX == targetX && startY == targetY) {
            return new int[] { startX, startY };
        }

        int dimension = map.getDimension();
        boolean[][] visited = new boolean[dimension][dimension];
        int[][][] previous = new int[dimension][dimension][];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] { startX, startY });
        visited[startX][startY] = true;

        int[][] directions = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

        while (!queue.isEmpty()) {
            int[] cell = queue.remove();
            if (cell[0] == targetX && cell[1] == targetY) {
                while (previous[cell[0]][cell[1]] != null) {
                    int[] parent = previous[cell[0]][cell[1]];
                    if (parent[0] == startX && parent[1] == startY) {
                        break;
                    }
                    cell = parent;
                }
                return new int[] { cell[0], cell[1] };
            }

            for (int[] dir : directions) {
                int nextX = cell[0] + dir[0];
                int nextY = cell[1] + dir[1];
                if (!map.isBlocked(nextX, nextY) && !visited[nextX][nextY]) {
                    visited[nextX][nextY] = true;
                    previous[nextX][nextY] = cell;
                    queue.add(new int[] { nextX, nextY });
                }
            }
        }
        return new int[] { startX, startY };
    }
}
