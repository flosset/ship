package com.example.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite node in the Composite pattern representing a group (pod) of
 * SeaMonsterComponents, which may contain individual SeaMonsters or nested MonsterPods.
 */
public class MonsterPod implements SeaMonsterComponent {
    private final String name;
    private final List<SeaMonsterComponent> members = new ArrayList<>();

    public MonsterPod(String name) {
        this.name = name;
    }

    public void add(SeaMonsterComponent component) {
        members.add(component);
    }

    public void remove(SeaMonsterComponent component) {
        members.remove(component);
    }

    public List<SeaMonsterComponent> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public String getName() {
        return name;
    }

    @Override
    public void swim() {
        for (SeaMonsterComponent member : members) {
            member.swim();
        }
    }

    @Override
    public boolean occupies(int x, int y) {
        for (SeaMonsterComponent member : members) {
            if (member.occupies(x, y)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<int[]> getPositions() {
        List<int[]> positions = new ArrayList<>();
        for (SeaMonsterComponent member : members) {
            positions.addAll(member.getPositions());
        }
        return positions;
    }
}
