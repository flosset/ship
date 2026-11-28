package com.example;

/**
 * Represents a whirlpool that transports Columbus's ship from an entry cell
 * to a designated exit cell across the ocean (Snakes and Ladders mechanic).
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
