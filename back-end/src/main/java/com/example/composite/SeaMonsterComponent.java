package com.example.composite;

import java.util.List;

/**
 * Component interface in the Composite pattern.
 * Allows individual SeaMonsters and hierarchical MonsterPods to be managed uniformly.
 */
public interface SeaMonsterComponent {
    /**
     * Moves this monster (or all monsters in this group) by one step.
     */
    void swim();

    /**
     * Returns true if this monster (or any monster in this group) occupies (x, y).
     */
    boolean occupies(int x, int y);

    /**
     * Returns all (x, y) coordinates currently occupied by this component.
     */
    List<int[]> getPositions();
}
