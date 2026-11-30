package com.example;

/**
 * Represents a whirlpool 
 */
public class Whirlpool {
    private final int entryX;
    private final int entryY;
    private final int exitX;
    private final int exitY;

    public Whirlpool(int entryX, int entryY, int exitX, int exitY) {
        this.entryX = entryX;
        this.entryY = entryY;
        this.exitX = exitX;
        this.exitY = exitY;
    }

    public boolean isEntry(int x, int y) {
        return entryX == x && entryY == y;
    }

    public int getEntryX() {
        return entryX;
    }

    public int getEntryY() {
        return entryY;
    }

    public int getExitX() {
        return exitX;
    }

    public int getExitY() {
        return exitY;
    }
}
