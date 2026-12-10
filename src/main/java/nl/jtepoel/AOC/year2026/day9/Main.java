
package nl.jtepoel.AOC.year2026.day9;

import java.util.*;

import nl.jtepoel.AOC.utils.Grid;
import nl.jtepoel.AOC.utils.Point;
import nl.jtepoel.AOC.utils.Utils;

public class Main {

    Utils utils = new Utils();

    private enum Side {
        UP, DOWN, LEFT, RIGHT
    }

    private record Direction(int dx, int dy, Side side, Side opposite) {}

    private static final List<Direction> DIRECTIONS = List.of(
            new Direction(0, -1, Side.UP, Side.DOWN),
            new Direction(0, 1, Side.DOWN, Side.UP),
            new Direction(-1, 0, Side.LEFT, Side.RIGHT),
            new Direction(1, 0, Side.RIGHT, Side.LEFT)
    );

    private static final List<Character> SHAPES =
            List.of('|', '-', 'F', '7', 'L', 'J');

    private static final Map<Character, Set<Side>> CONNECTIONS = Map.of(
            '|', Set.of(Side.UP, Side.DOWN),
            '-', Set.of(Side.LEFT, Side.RIGHT),
            'F', Set.of(Side.DOWN, Side.RIGHT),
            '7', Set.of(Side.DOWN, Side.LEFT),
            'L', Set.of(Side.UP, Side.RIGHT),
            'J', Set.of(Side.UP, Side.LEFT)
    );



    private int width;
    private int height;

    public static void main(String[] args) {
        long start = System.currentTimeMillis();

        Main main = new Main();

        String part1 = main.part1();
        long part1Time = System.currentTimeMillis() - start;

        String part2 = main.part2();
        long part2Time = System.currentTimeMillis() - start - part1Time;

        System.out.println("Part 1: " + part1 + " took " + part1Time + "ms");
        System.out.println("Part 2: " + part2 + " took " + part2Time + "ms");
    }

    public Grid<Character> getInput() {
        return utils.getGrids(
                utils.getLines(Utils.LOCSRC + "/year2026/day9/input.txt")
        ).getFirst();
    }

    public String part1() {
        Grid<Set<Character>> candidateSets = createCandidateSets(getInput());

        boolean valid = forceUntilStable(candidateSets, candidateSets.getPoints());

        return !valid
                ? "No solution"
                : String.valueOf(calculateCost(candidateSets));
    }

    public String part2() {
        Grid<Set<Character>> candidateSets = createCandidateSets(getInput());

        Grid<Set<Character>> result = dfs(
                candidateSets, candidateSets.getPoints()
        );

        return result == null
                ? "No solution"
                : String.valueOf(calculateCost(result));
    }


    private Grid<Set<Character>> createCandidateSets(Grid<Character> input) {
        width = input.getMaxX() + 1;
        height = input.getMaxY() + 1;

        Grid<Set<Character>> candidateSets = new Grid<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                char tile = input.get(x, y);

                if (tile == '#') {
                    continue;
                }

                Set<Character> candidates = tile == '.'
                        ? new HashSet<>(SHAPES)
                        : new HashSet<>(Set.of(tile));

                candidateSets.set(x, y, candidates);
            }
        }

        return candidateSets;
    }


    private Grid<Set<Character>> copy(Grid<Set<Character>> candidateSets) {
        Grid<Set<Character>> result = new Grid<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Set<Character> candidates = candidateSets.get(x, y);

                if (candidates != null) {
                    result.set(x, y, new HashSet<>(candidates));
                }
            }
        }

        return result;
    }


    private void addNeighbours(
            List<Point> queue,
            Grid<Set<Character>> candidateSets,
            Point point
    ) {
        for (Direction direction : DIRECTIONS) {
            Point neighbour = new Point(point.x + direction.dx(), point.y + direction.dy());

            if (candidateSets.get(neighbour.x, neighbour.y) != null) {
                queue.add(neighbour);
            }
        }
    }

    private Grid<Set<Character>> dfs(
            Grid<Set<Character>> candidateSets,
            List<Point> initial
    ) {
        List<Point> queue = new ArrayList<>(initial);

        while (!queue.isEmpty()) {
            if (!forceUntilStable(candidateSets, queue)) {
                return null;
            }

            queue = cut(candidateSets);

            if (queue == null) {
                return null;
            }

        }

        Point best = null;

        for (Point point : candidateSets.getPoints()) {
            int size = candidateSets.get(point.x, point.y).size();

            if (size > 1 && (best == null
                    || size < candidateSets.get(best.x, best.y).size())) {
                best = point;
            }
        }

        if (best == null) {
            return candidateSets;
        }

        for (char shape : candidateSets.get(best.x, best.y)) {

            Grid<Set<Character>> branch = copy(candidateSets);

            branch.set(best.x, best.y, new HashSet<>(Set.of(shape)));

            List<Point> next = new ArrayList<>();
            next.add(best);
            addNeighbours(next, branch, best);

            Grid<Set<Character>> result = dfs(branch, next);

            if (result != null) {
                return result;
            }
        }

        return null;
    }

    private boolean forceUntilStable(
            Grid<Set<Character>> candidateSets,
            List<Point> queue
    ) {
        while (!queue.isEmpty()) {

            Point point = queue.removeLast();

            Set<Character> current = candidateSets.get(point.x, point.y);
            Set<Character> keep = new HashSet<>();

            for (char shape : current) {
                if (fits(candidateSets, point, shape)) {
                    keep.add(shape);
                }
            }

            if (keep.isEmpty()) {
                return false;
            }

            if (!keep.equals(current)) {
                candidateSets.set(point.x, point.y, keep);
                addNeighbours(queue, candidateSets, point);
            }
        }

        return true;
    }


    private boolean fits(
            Grid<Set<Character>> candidateSets,
            Point point,
            char shape
    ) {
        for (Direction direction : DIRECTIONS) {

            Point neighbour = new Point(point.x + direction.dx(), point.y + direction.dy());

            boolean connects =
                    CONNECTIONS.get(shape).contains(direction.side());

                    Set<Character> candidates = candidateSets.get(neighbour.x, neighbour.y);

            if (candidates == null) {
                if (connects) {
                    return false;
                }
                continue;
            }

            boolean supported = false;

            for (char other : candidates) {

                boolean connectsBack =
                        CONNECTIONS.get(other).contains(direction.opposite());

                if (connects == connectsBack) {
                    supported = true;
                    break;
                }
            }

            if (!supported) {
                return false;
            }
        }

        return true;
    }


    private List<Point> cut(Grid<Set<Character>> candidateSets) {

        Grid<List<Point>> adj = new Grid<>();

        int total = candidateSets.size();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Point point = new Point(x, y);

                Set<Character> candidates = candidateSets.get(x, y);

                if (candidates == null) {
                    continue;
                }

                List<Point> neighbours = new ArrayList<>();

                for (Direction direction : DIRECTIONS) {

                    Point neighbour = new Point(point.x + direction.dx(), point.y + direction.dy());

                    if (candidateSets.get(neighbour.x, neighbour.y) == null) {
                        continue;
                    }

                    boolean forced = true;

                    for (char shape : candidates) {
                        if (!CONNECTIONS.get(shape).contains(direction.side())) {
                            forced = false;
                            break;
                        }
                    }

                    if (forced) {
                        neighbours.add(neighbour);
                    }
                }

                adj.set(x, y, neighbours);
            }
        }

        List<Point> queue = new ArrayList<>();
        Set<Point> seen = new HashSet<>();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Point start = new Point(x, y);
                List<Point> neighbours = adj.get(x, y);

                if (neighbours == null
                        || neighbours.size() != 1
                        || seen.contains(start)) {
                    continue;
                }

                Point previous = start;
                Point current = neighbours.getFirst();

                Set<Point> path = new HashSet<>();
                path.add(start);

                while (adj.get(current.x, current.y).size() == 2) {

                    path.add(current);

                    List<Point> next = adj.get(current.x, current.y);

                    Point following = next.getFirst().equals(previous)
                            ? next.get(1)
                            : next.getFirst();

                    previous = current;
                    current = following;
                }

                seen.addAll(path);
                seen.add(current);

                int dx = current.x - start.x;
                int dy = current.y - start.y;

                if (Math.abs(dx) + Math.abs(dy) == 1
                        && path.size() + 1 < total) {

                    Direction closing = null;

                    for (Direction direction : DIRECTIONS) {
                        if (direction.dx() == dx && direction.dy() == dy) {
                            closing = direction;
                            break;
                        }
                    }

                    Set<Character> startCandidates =
                            candidateSets.get(start.x, start.y);

                    Set<Character> endCandidates =
                            candidateSets.get(current.x, current.y);

                    Direction finalClosing = closing;

                    startCandidates.removeIf(
                            shape -> CONNECTIONS.get(shape)
                                    .contains(finalClosing.side())
                    );

                    endCandidates.removeIf(
                            shape -> CONNECTIONS.get(shape)
                                    .contains(finalClosing.opposite())
                    );

                    if (startCandidates.isEmpty() || endCandidates.isEmpty()) {
                        return null;
                    }

                    addNeighbours(queue, candidateSets, start);
                    addNeighbours(queue, candidateSets, current);
                }
            }
        }

        Point ringStart = null;

        for (int y = 0; y < height && ringStart == null; y++) {
            for (int x = 0; x < width; x++) {

                Point point = new Point(x, y);
                List<Point> neighbours = adj.get(x, y);

                if (neighbours != null
                        && neighbours.size() == 2
                        && !seen.contains(point)) {
                    ringStart = point;
                    break;
                }
            }
        }

        if (ringStart != null) {

            Point previous = ringStart;
            Point current = adj.get(ringStart.x, ringStart.y).getFirst();

            int size = 1;

            while (!current.equals(ringStart)) {

                List<Point> neighbours = adj.get(current.x, current.y);

                Point next = neighbours.getFirst().equals(previous)
                        ? neighbours.get(1)
                        : neighbours.getFirst();

                previous = current;
                current = next;
                size++;
            }

            if (size != total) {
                return null;
            }
        }

        return queue;
    }

    private long calculateCost(Grid<Set<Character>> candidateSets) {

        long total = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {

                Set<Character> candidates = candidateSets.get(x, y);

                if (candidates == null || candidates.size() != 1) {
                    continue;
                }

                char shape = candidates.iterator().next();

                long positionFactor = 1 + y + 1000L * x;

                total += positionFactor *
                        switch (shape) {
                            case '|' -> 2;
                            case '-' -> 3;
                            case 'F' -> 5;
                            case '7' -> 7;
                            case 'L' -> 11;
                            case 'J' -> 13;
                            default -> throw new IllegalStateException("Unexpected value: " + shape);
                        };
            }
        }

        return total;
    }
}
