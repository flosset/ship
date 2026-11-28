package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import com.example.composite.MonsterPod;
import com.example.composite.SeaMonster;
import com.example.composite.SeaMonsterComponent;
import com.example.factory.ChaserPirateFactory;
import com.example.factory.InterceptorPirateFactory;
import com.example.factory.PatrolPirateFactory;
import com.example.factory.PirateShipFactory;

/**
 * Main game controller that manages the ocean map, player ship,
 * pirate ships, sea monsters, whirlpools, and win/loss state.
 */
public class Game {
    private final OceanMap oceanMap;
    private final Ship ship;
    private final List<PirateShip> pirates = new ArrayList<>();
    private final MonsterPod monsterSwarm = new MonsterPod("Ocean Swarm");
    private final List<Whirlpool> whirlpools = new ArrayList<>();
    private final int treasureX;
    private final int treasureY;
    private final Random random = new Random();

    private static final String DEFAULT_MESSAGE =
            "Find the treasure before the pirates or sea monsters catch you!";

    private GameStatus status = GameStatus.PLAYING;
    private String message = DEFAULT_MESSAGE;

    public Game() {
        this.oceanMap = OceanMap.getInstance();
        this.oceanMap.reset();

        this.ship = createShip();
        int[] treasurePos = placeTreasure();
        this.treasureX = treasurePos[0];
        this.treasureY = treasurePos[1];
        createPirates();
        createSeaMonsters();
        createWhirlpools();
    }

    private Ship createShip() {
        if (!oceanMap.isBlocked(1, 1)) {
            return new Ship(1, 1);
        }
        for (int x = 0; x < oceanMap.getDimension(); x++) {
            for (int y = 0; y < oceanMap.getDimension(); y++) {
                if (!oceanMap.isBlocked(x, y)) {
                    return new Ship(x, y);
                }
            }
        }
        throw new IllegalStateException("No water cell is available for the ship.");
    }

    private int[] placeTreasure() {
        int dim = oceanMap.getDimension();
        for (int attempt = 0; attempt < 300; attempt++) {
            int x = random.nextInt(dim);
            int y = random.nextInt(dim);
            int dist = Math.abs(x - ship.getX()) + Math.abs(y - ship.getY());
            if (dist >= dim / 2 && oceanMap.isReachable(ship.getX(), ship.getY(), x, y)) {
                return new int[] { x, y };
            }
        }
        for (int x = dim - 1; x >= 0; x--) {
            for (int y = dim - 1; y >= 0; y--) {
                if (!(x == ship.getX() && y == ship.getY())
                        && oceanMap.isReachable(ship.getX(), ship.getY(), x, y)) {
                    return new int[] { x, y };
                }
            }
        }
        throw new IllegalStateException("No reachable cell is available for the treasure.");
    }

    private void createPirates() {
        int dim = oceanMap.getDimension();
        List<int[]> guardWaypoints = buildPatrolWaypoints(treasureX, treasureY, 3);

        // create one pirate of each type using the factory subclasses
        PirateShipFactory[] factories = {
            new ChaserPirateFactory(),
            new InterceptorPirateFactory(),
            new PatrolPirateFactory(guardWaypoints)
        };

        int[][] preferredSpawns = {
            { dim - 2, 1 },
            { 1, dim - 2 },
            { Math.max(0, treasureX - 2), Math.max(0, treasureY - 2) }
        };

        for (int i = 0; i < factories.length; i++) {
            int[] spawn = findNearestOpenCell(preferredSpawns[i][0], preferredSpawns[i][1]);
            PirateShip pirate = factories[i].spawnPirate(spawn[0], spawn[1], oceanMap, ship);
            pirates.add(pirate);
        }
    }

    private List<int[]> buildPatrolWaypoints(int centerX, int centerY, int radius) {
        int dim = oceanMap.getDimension();
        int[][] offsets = {
            { -radius, -radius },
            { radius, -radius },
            { radius, radius },
            { -radius, radius }
        };
        List<int[]> points = new ArrayList<>();
        for (int[] offset : offsets) {
            int wx = Math.max(0, Math.min(dim - 1, centerX + offset[0]));
            int wy = Math.max(0, Math.min(dim - 1, centerY + offset[1]));
            points.add(findNearestOpenCell(wx, wy));
        }
        return points;
    }

    private void createSeaMonsters() {
        int dim = oceanMap.getDimension();
        int mid = dim / 2;

        // group two monsters into a sub-pod and add one standalone monster to the swarm
        MonsterPod northernPod = new MonsterPod("Northern Pod");
        addMonsterInZone(northernPod, mid - 3, mid + 2, 2, mid - 2);
        addMonsterInZone(northernPod, 2, mid - 2, mid, dim - 3);
        monsterSwarm.add(northernPod);

        addMonsterInZone(monsterSwarm, mid, dim - 2, mid - 2, dim - 3);
    }

    private void addMonsterInZone(MonsterPod targetPod, int minX, int maxX, int minY, int maxY) {
        int[] start = findOpenCellInZone(minX, maxX, minY, maxY);
        if (start != null) {
            targetPod.add(new SeaMonster(start[0], start[1], minX, maxX, minY, maxY, oceanMap));
        }
    }

    private void createWhirlpools() {
        int dim = oceanMap.getDimension();
        int pairsToCreate = 2;

        for (int i = 0; i < pairsToCreate; i++) {
            int[] entry = findRandomFreeCell(dim);
            int[] exit = findRandomFreeCellFarFrom(dim, entry[0], entry[1], 5);
            if (entry != null && exit != null) {
                whirlpools.add(new Whirlpool(entry[0], entry[1], exit[0], exit[1]));
            }
        }
    }

    private int[] findRandomFreeCell(int dim) {
        for (int attempt = 0; attempt < 200; attempt++) {
            int x = random.nextInt(dim);
            int y = random.nextInt(dim);
            if (isFreeSpawnCell(x, y)) {
                return new int[] { x, y };
            }
        }
        return null;
    }

    private int[] findRandomFreeCellFarFrom(int dim, int fromX, int fromY, int minDist) {
        for (int attempt = 0; attempt < 200; attempt++) {
            int x = random.nextInt(dim);
            int y = random.nextInt(dim);
            int dist = Math.abs(x - fromX) + Math.abs(y - fromY);
            if (dist >= minDist && isFreeSpawnCell(x, y)) {
                return new int[] { x, y };
            }
        }
        return findRandomFreeCell(dim);
    }

    private int[] findOpenCellInZone(int minX, int maxX, int minY, int maxY) {
        for (int attempt = 0; attempt < 50; attempt++) {
            int x = minX + random.nextInt(maxX - minX + 1);
            int y = minY + random.nextInt(maxY - minY + 1);
            if (isFreeSpawnCell(x, y)) {
                return new int[] { x, y };
            }
        }
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                if (isFreeSpawnCell(x, y)) {
                    return new int[] { x, y };
                }
            }
        }
        return null;
    }

    private int[] findNearestOpenCell(int targetX, int targetY) {
        int dim = oceanMap.getDimension();
        for (int radius = 0; radius < dim; radius++) {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    int x = targetX + dx;
                    int y = targetY + dy;
                    if (isFreeSpawnCell(x, y)) {
                        return new int[] { x, y };
                    }
                }
            }
        }
        throw new IllegalStateException("No open water cell available.");
    }

    private boolean isFreeSpawnCell(int x, int y) {
        if (oceanMap.isBlocked(x, y)) {
            return false;
        }
        if (x == ship.getX() && y == ship.getY()) {
            return false;
        }
        if (x == treasureX && y == treasureY) {
            return false;
        }
        for (PirateShip p : pirates) {
            if (p.getX() == x && p.getY() == y) {
                return false;
            }
        }
        for (Whirlpool w : whirlpools) {
            if ((w.getEntryX() == x && w.getEntryY() == y)
                    || (w.getExitX() == x && w.getExitY() == y)) {
                return false;
            }
        }
        return !monsterSwarm.occupies(x, y);
    }

    private void moveShipTo(int nextX, int nextY) {
        if (status != GameStatus.PLAYING) {
            return;
        }
        if (oceanMap.isBlocked(nextX, nextY)) {
            return;
        }

        if (nextX == treasureX && nextY == treasureY) {
            ship.deleteObservers();
            ship.setLocation(nextX, nextY);
            status = GameStatus.WON;
            message = "You found the treasure! Christopher Columbus wins!";
            return;
        }

        if (monsterSwarm.occupies(nextX, nextY)) {
            ship.deleteObservers();
            ship.setLocation(nextX, nextY);
            status = GameStatus.LOST;
            message = "Caught by a sea monster! Game over.";
            return;
        }

        for (PirateShip p : pirates) {
            if (p.getX() == nextX && p.getY() == nextY) {
                ship.deleteObservers();
                ship.setLocation(nextX, nextY);
                status = GameStatus.LOST;
                message = "Captured by a pirate ship! Game over.";
                return;
            }
        }

        int finalX = nextX;
        int finalY = nextY;
        message = DEFAULT_MESSAGE;

        for (Whirlpool w : whirlpools) {
            if (w.isEntry(nextX, nextY)) {
                finalX = w.getExitX();
                finalY = w.getExitY();
                message = "Swept through a whirlpool to (" + finalX + ", " + finalY + ")!";
                break;
            }
        }

        // moving the ship notifies all observing pirates automatically
        ship.setLocation(finalX, finalY);

        // move every sea monster and pod in the swarm
        monsterSwarm.swim();

        evaluateEndConditions();
    }

    private void evaluateEndConditions() {
        for (PirateShip pirate : pirates) {
            if (pirate.getX() == ship.getX() && pirate.getY() == ship.getY()) {
                status = GameStatus.LOST;
                message = "Captured by a pirate ship (" + pirate.getStrategyName() + ")! Game over.";
                return;
            }
        }
        if (monsterSwarm.occupies(ship.getX(), ship.getY())) {
            status = GameStatus.LOST;
            message = "Caught by a sea monster! Game over.";
        }
    }

    public void goEast() {
        moveShipTo(ship.getX() + 1, ship.getY());
    }

    public void goWest() {
        moveShipTo(ship.getX() - 1, ship.getY());
    }

    public void goNorth() {
        moveShipTo(ship.getX(), ship.getY() - 1);
    }

    public void goSouth() {
        moveShipTo(ship.getX(), ship.getY() + 1);
    }

    public OceanMap getOceanMap() {
        return oceanMap;
    }

    public Ship getShip() {
        return ship;
    }

    public List<PirateShip> getPirates() {
        return Collections.unmodifiableList(pirates);
    }

    public SeaMonsterComponent getMonsterSwarm() {
        return monsterSwarm;
    }

    public List<Whirlpool> getWhirlpools() {
        return Collections.unmodifiableList(whirlpools);
    }

    public int getTreasureX() {
        return treasureX;
    }

    public int getTreasureY() {
        return treasureY;
    }

    public GameStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
