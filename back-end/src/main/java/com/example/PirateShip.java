package com.example;

import java.util.Observable;
import java.util.Observer;
import com.example.strategy.BfsChaseStrategy;
import com.example.strategy.PirateMovementStrategy;

/**
 * Pirate ship that observes Christopher Columbus's ship (Observer pattern)
 * and delegates movement decisions to a pluggable PirateMovementStrategy (Strategy pattern).
 */
public class PirateShip implements Observer {
    private int x;
    private int y;
    private final OceanMap oceanMap;
    private PirateMovementStrategy movementStrategy;
    private int targetX;
    private int targetY;

    public PirateShip(int x, int y, OceanMap oceanMap) {
        this(x, y, oceanMap, new BfsChaseStrategy());
    }

    public PirateShip(int x, int y, OceanMap oceanMap, PirateMovementStrategy movementStrategy) {
        this.x = x;
        this.y = y;
        this.oceanMap = oceanMap;
        this.movementStrategy = movementStrategy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public PirateMovementStrategy getMovementStrategy() {
        return movementStrategy;
    }

    public void setMovementStrategy(PirateMovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public String getStrategyName() {
        return movementStrategy.getName();
    }

    @Override
    public void update(Observable observable, Object argument) {
        if (observable instanceof Ship ship) {
            targetX = ship.getX();
            targetY = ship.getY();
            int[] next = movementStrategy.computeNextMove(x, y, ship, oceanMap);
            this.x = next[0];
            this.y = next[1];
        }
    }

    public int getTargetX() {
        return targetX;
    }

    public int getTargetY() {
        return targetY;
    }
}
