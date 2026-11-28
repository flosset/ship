package com.example.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import com.example.OceanMap;

/**
 * Leaf in the Composite pattern representing a single sea monster
 * that swims within a bounded rectangular zone of the ocean.
 */
public class SeaMonster implements SeaMonsterComponent {
    private int x;
    private int y;
    private final int minX;
    private final int maxX;
    private final int minY;
    private final int maxY;
    private final OceanMap oceanMap;
    private final Random random = new Random();

    public SeaMonster(int x, int y, int minX, int maxX, int minY, int maxY, OceanMap oceanMap) {
        this.x = x;
        this.y = y;
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
        this.oceanMap = oceanMap;
    }

    @Override
    public void swim() {
        int[][] directions = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };
        List<int[]> validMoves = new ArrayList<>();

        for (int[] dir : directions) {
            int nextX = x + dir[0];
            int nextY = y + dir[1];
            if (nextX >= minX && nextX <= maxX
                    && nextY >= minY && nextY <= maxY
                    && !oceanMap.isBlocked(nextX, nextY)) {
                validMoves.add(new int[] { nextX, nextY });
            }
        }

        if (!validMoves.isEmpty()) {
            int[] chosen = validMoves.get(random.nextInt(validMoves.size()));
            this.x = chosen[0];
            this.y = chosen[1];
        }
    }

    @Override
    public boolean occupies(int x, int y) {
        return this.x == x && this.y == y;
    }

    @Override
    public List<int[]> getPositions() {
        return Collections.singletonList(new int[] { x, y });
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
