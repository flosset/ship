package com.example;

import java.util.List;

/**
 * Serializes the current Game into a JSON string to send back over HTTP.
 */
public class GameState {
    private final Game game;

    private GameState(Game game) {
        this.game = game;
    }

    public static GameState forGame(Game game) {
        return new GameState(game);
    }

    public String toJson() {
        OceanMap map = game.getOceanMap();
        Ship ship = game.getShip();
        List<PirateShip> pirates = game.getPirates();
        List<int[]> monsterPositions = game.getMonsterSwarm().getPositions();
        List<Whirlpool> whirlpools = game.getWhirlpools();
        int dim = map.getDimension();

        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"dimension\":").append(dim).append(",");
        sb.append("\"status\":\"").append(game.getStatus().name()).append("\",");
        sb.append("\"message\":\"").append(escapeJson(game.getMessage())).append("\",");
        sb.append("\"ship\":{\"x\":").append(ship.getX()).append(",\"y\":").append(ship.getY()).append("},");
        sb.append("\"treasure\":{\"x\":").append(game.getTreasureX()).append(",\"y\":").append(game.getTreasureY()).append("},");

        sb.append("\"pirates\":[");
        for (int i = 0; i < pirates.size(); i++) {
            PirateShip p = pirates.get(i);
            if (i > 0) sb.append(",");
            sb.append("{\"x\":").append(p.getX())
              .append(",\"y\":").append(p.getY())
              .append(",\"strategy\":\"").append(escapeJson(p.getStrategyName())).append("\"}");
        }
        sb.append("],");

        sb.append("\"seaMonsters\":[");
        for (int i = 0; i < monsterPositions.size(); i++) {
            int[] pos = monsterPositions.get(i);
            if (i > 0) sb.append(",");
            sb.append("{\"x\":").append(pos[0]).append(",\"y\":").append(pos[1]).append("}");
        }
        sb.append("],");

        sb.append("\"whirlpools\":[");
        for (int i = 0; i < whirlpools.size(); i++) {
            Whirlpool w = whirlpools.get(i);
            if (i > 0) sb.append(",");
            sb.append("{\"entry\":{\"x\":").append(w.getEntryX()).append(",\"y\":").append(w.getEntryY())
              .append("},\"exit\":{\"x\":").append(w.getExitX()).append(",\"y\":").append(w.getExitY()).append("}}");
        }
        sb.append("],");

        sb.append("\"islands\":[");
        boolean firstIsland = true;
        boolean[][] grid = map.getMap();
        for (int x = 0; x < dim; x++) {
            for (int y = 0; y < dim; y++) {
                if (grid[x][y]) {
                    if (!firstIsland) sb.append(",");
                    sb.append("{\"x\":").append(x).append(",\"y\":").append(y).append("}");
                    firstIsland = false;
                }
            }
        }
        sb.append("]");
        sb.append("}");
        return sb.toString();
    }

    private String escapeJson(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
