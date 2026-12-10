package nl.jtepoel.AOC.utils;

import java.util.*;

public class Grid<A> {
    private final Map<Point, A> grid;
    private final Map<A, List<Point>> frequency;
    public final static int[][] DIRECTIONS = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    public final static int[][] DIRECTIONS8 = new int[][]{{-1, 0}, {1, 0}, {0, -1}, {0, 1}, {-1, 1}, {1, 1}, {-1, -1}, {1, -1}};
    private Integer minY = null;
    private Integer maxY = null;
    private Integer minX = null;
    private Integer maxX = null;


    public Grid() {
        grid = new HashMap<>();
        frequency = new HashMap<>();
    }

    public void set(Point point, A value) {
        grid.put(point, value);
        frequency.putIfAbsent(value, new ArrayList<>());
        frequency.get(value).add(point);

        if (minX == null || point.x < minX) {
            minX = point.x;
        }
        if (maxX == null || point.x > maxX) {
            maxX = point.x;
        }
        if (minY == null || point.y < minY) {
            minY = point.y;
        }
        if (maxY == null || point.y > maxY) {
            maxY = point.y;
        }
    }

    public void set(int x, int y, A value) {
        grid.put(new Point(x, y), value);
        frequency.putIfAbsent(value, new ArrayList<>());
        frequency.get(value).add(new Point(x, y));
        if (minX == null || x < minX) {
            minX = x;
        }
        if (maxX == null || x > maxX) {
            maxX = x;
        }
        if (minY == null || y < minY) {
            minY = y;
        }
        if (maxY == null || y > maxY) {
            maxY = y;
        }
    }

    public A get(Point point) {
        return grid.get(point);
    }

    public A get(int x, int y) {
        return grid.get(new Point(x, y));
    }

    public boolean contains(Point point) {
        return grid.containsKey(point);
    }

    public boolean contains(int x, int y) {
        return grid.containsKey(new Point(x, y));
    }

    public void remove(Point point) {
        frequency.get(grid.get(point)).remove(point);
        grid.remove(point);
    }

    public void remove(int x, int y) {
        frequency.get(grid.get(new Point(x, y))).remove(new Point(x, y));
        grid.remove(new Point(x, y));
    }

    public int size() {
        return grid.size();
    }

    public Pair<Integer, Integer> getDimensions() {
        return new Pair<>(getMaxX(), getMaxY());
    }

    public void clear() {
        grid.clear();
    }

    public List<Point> getNeighbours(Point point, int[][] directions) {
        List<Point> neighbours = new ArrayList<>();
        for (int[] direction : directions) {
            Point neighbour = new Point(point.x + direction[0], point.y + direction[1]);
            if (contains(neighbour)) {
                neighbours.add(neighbour);
            }
        }

        return neighbours;
    }

    public List<A> getNeighbourValues(Point point, int[][] directions) {
        List<A> neighbours = new ArrayList<>();
        for (int[] direction : directions) {
            Point neighbour = new Point(point.x + direction[0], point.y + direction[1]);
            if (contains(neighbour)) {
                neighbours.add(get(neighbour));
            }
        }

        return neighbours;
    }


    protected Map<Point, A> getGrid() {
        return grid;
    }

    public int getMinY() {
        return minY == null ? 0 : minY;
    }

    public int getMaxY() {
        return maxY == null ? 0 : maxY;
    }

    public int getMinX() {
        return minX == null ? 0 : minX;
    }

    public int getMaxX() {
        return maxX == null ? 0 : maxX;
    }

    public void print(A defaultValue) {
        int minX = getMinX();
        int maxX = getMaxX();
        int minY = getMinY();
        int maxY = getMaxY();

        System.out.println();
        for (int i = minY; i <= maxY; i++) {
            for (int j = minX; j <= maxX; j++) {
                System.out.print(getOrDefault(j, i, defaultValue));
            }
            System.out.println();
        }
        System.out.println();

    }

    public A getOrDefault(int x, int y, A i1) {
        Point p = new Point(x, y);
        if (contains(p)) {
            return get(p);
        }
        return i1;
    }

    public A getOrDefault(Point point, A i1) {
        if (contains(point)) {
            return get(point);
        }
        return i1;
    }

    public Grid<A> copy() {
        Grid<A> copy = new Grid<>();
        for (Point point : grid.keySet()) {
            copy.set(new Point(point.getX(), point.getY()), grid.get(point));
        }
        return copy;

    }

    public boolean inRange(Point p2) {
        return p2.getX() >= 0 && p2.getX() <= getMaxX() && p2.getY() >= 0 && p2.getY() <= getMaxY();
    }


    public Map<A, List<Point>> getFrequency() {
        return new HashMap<>() {{
            putAll(frequency);
        }};
    }

    public List<List<Point>> connectedComponents() {
        // connected if they are neighbours
        Set<Point> visited = new HashSet<>();
        List<List<Point>> components = new ArrayList<>();
        for (Point point : grid.keySet()) {

            if (visited.contains(point)) {
                continue;
            }

            Queue<Point> queue = new LinkedList<>();
            queue.add(point);
            List<Point> component = new ArrayList<>();
            while (!queue.isEmpty()) {
                Point current = queue.poll();
                if (visited.contains(current)) {
                    continue;
                }

                A value = get(current);

                visited.add(current);

                component.add(current);
                for (Point neighbour : getNeighbours(current, Grid.DIRECTIONS)) {
                    if (get(neighbour).equals(value)) {
                        queue.add(neighbour);
                    }
                }
            }
            components.add(component);
        }

        return components;
    }

    public Point find(A value) {
        for (Point point : grid.keySet()) {
            if (get(point).equals(value)) {
                return point;
            }
        }
        return null;
    }

    public List<Point> find_all(A value) {
        List<Point> points = new ArrayList<>();
        for (Point point : grid.keySet()) {
            if (get(point) != null && get(point).equals(value)) {
                points.add(point);
            }
        }
        return points;
    }

    public List<List<A>> columns() {
        List<List<A>> columns = new ArrayList<>();
        for (int i = getMinX(); i <= getMaxX(); i++) {
            List<A> column = new ArrayList<>();
            for (int j = getMinY(); j <= getMaxY(); j++) {
                column.add(getOrDefault(i, j, null));
            }
            columns.add(column);
        }
        return columns;
    }

    public List<List<A>> rows() {
        List<List<A>> rows = new ArrayList<>();
        for (int i = getMinY(); i <= getMaxY(); i++) {
            List<A> row = new ArrayList<>();
            for (int j = getMinX(); j <= getMaxX(); j++) {
                row.add(getOrDefault(j, i, null));
            }
            rows.add(row);
        }
        return rows;
    }

    public List<Point> getPoints() {
        return new ArrayList<>(grid.keySet());
    }

    public Map<Point, Integer> dijkstra(Point start) {
        Map<Point, Integer> distances = new HashMap<>();
        PriorityQueue<Point> queue = new PriorityQueue<>(
                Comparator.comparingInt(distances::get)
        );

        distances.put(start, 0);
        queue.add(start);

        while (!queue.isEmpty()) {
            Point current = queue.poll();
            int distance = distances.get(current);

            for (Point neighbour : getNeighbours(current, DIRECTIONS)) {
                if (get(neighbour) == null) {
                    continue;
                }

                int newDistance = distance + 1;

                if (!distances.containsKey(neighbour) ||
                        newDistance < distances.get(neighbour)) {

                    distances.put(neighbour, newDistance);
                    queue.remove(neighbour);
                    queue.add(neighbour);
                }
            }
        }

        return distances;
    }

    public void floadFill(Point point, A value) {
        int minX = getMinX();
        int maxX = getMaxX();
        int minY = getMinY();
        int maxY = getMaxY();
        LinkedHashSet<Point> queue = new LinkedHashSet<>();
        queue.add(point);
        while (!queue.isEmpty()) {

            Point current = queue.removeFirst();

            set(current, value);

            for (int[] neighbors : Grid.DIRECTIONS) {


                Point n = new Point(current.getX() + neighbors[0], current.getY() + neighbors[1]);

                if (minX - 1 > n.getX() || maxX + 1 < n.getX()) {
                    continue;
                }
                if (minY - 1 > n.getY() || maxY + 1 < n.getY()) {
                    continue;
                }

                if (get(n) == null) {
                    queue.add(n);
                }
            }

        }
    }
}
