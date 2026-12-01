package com.example.composite;

import java.util.List;

public interface SeaMonsterComponent {
    /**
     * Moves this monster (or all monsters in this group) by one step.
     */
    void swim();

    // Checks if any monster in this component occupies (x, y).
    boolean occupies(int x, int y);

    // Returns all (x, y) coordinates currently occupied by this component.
    List<int[]> getPositions();
}
