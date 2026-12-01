package com.example;

import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;

/**
 * Snapshot DTO that converts the current Game into JSON using Gson.
 */
public class GameState {
    private static final Gson GSON = new Gson();

    private final int dimension;
    private final String status;
    private final String message;
    private final PointDto ship;
    private final PointDto treasure;
    private final List<PirateDto> pirates;
    private final List<PointDto> seaMonsters;
    private final List<WhirlpoolDto> whirlpools;
    private final List<PointDto> islands;

    private record PointDto(int x, int y) {}
    private record PirateDto(int x, int y, String strategy) {}
    private record WhirlpoolDto(PointDto entry, PointDto exit) {}

    private GameState(Game game) {
        OceanMap map = game.getOceanMap();
        Ship playerShip = game.getShip();

        this.dimension = map.getDimension();
        this.status = game.getStatus().name();
        this.message = game.getMessage();
        this.ship = new PointDto(playerShip.getX(), playerShip.getY());
        this.treasure = new PointDto(game.getTreasureX(), game.getTreasureY());

        this.pirates = game.getPirates().stream()
                .map(p -> new PirateDto(p.getX(), p.getY(), p.getStrategyName()))
                .toList();

        this.seaMonsters = game.getMonsterSwarm().getPositions().stream()
                .map(pos -> new PointDto(pos[0], pos[1]))
                .toList();

        this.whirlpools = game.getWhirlpools().stream()
                .map(w -> new WhirlpoolDto(
                        new PointDto(w.getEntryX(), w.getEntryY()),
                        new PointDto(w.getExitX(), w.getExitY())))
                .toList();

        this.islands = new ArrayList<>();
        boolean[][] grid = map.getMap();
        for (int x = 0; x < dimension; x++) {
            for (int y = 0; y < dimension; y++) {
                if (grid[x][y]) {
                    this.islands.add(new PointDto(x, y));
                }
            }
        }
    }

    public static GameState forGame(Game game) {
        return new GameState(game);
    }

    public String toJson() {
        return GSON.toJson(this);
    }
}
