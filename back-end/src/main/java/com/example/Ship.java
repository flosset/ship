package com.example;

import java.util.Observable;

/**
 * Christopher Columbus's ship (Subject/Observable in the Observer pattern).
 * Tracks both position and last movement heading so intercepting pirates can predict motion.
 */
public class Ship extends Observable {
    private int x;
    private int y;
    private int lastDx;
    private int lastDy;

    public Ship() {
        this(0, 0);
    }

    public Ship(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getLastDx() {
        return lastDx;
    }

    public int getLastDy() {
        return lastDy;
    }

    public void setLocation(int x, int y) {
        if (this.x == x && this.y == y) {
            return;
        }
        this.lastDx = Integer.compare(x, this.x);
        this.lastDy = Integer.compare(y, this.y);
        this.x = x;
        this.y = y;
        setChanged();
        notifyObservers();
    }

    public void moveEast() {
        setLocation(x + 1, y);
    }

    public void moveWest() {
        setLocation(x - 1, y);
    }

    public void moveNorth() {
        setLocation(x, y - 1);
    }

    public void moveSouth() {
        setLocation(x, y + 1);
    }
}
