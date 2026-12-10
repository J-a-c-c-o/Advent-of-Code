package nl.jtepoel.AOC.year2026.day10;


import java.util.*;

import nl.jtepoel.AOC.utils.Grid;
import nl.jtepoel.AOC.utils.Point;
import nl.jtepoel.AOC.utils.Utils;

public class Main {

    Utils utils = new Utils();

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

    public List<Grid<Character>> getInput() {
        return utils.getGrids(utils.getLines(Utils.LOCSRC + "/year2026/day10/input.txt"));
    }

    public String part1() {
        List<Grid<Character>> grids = getInput();
        long prod = 1;
        for (Grid<Character> grid: grids) {

            for (Point p : grid.getPoints()) {
                if (grid.get(p).equals('#')) {
                    grid.set(p, null);
                }
            }
            long sum = 0;
            List<Point> starting_poss = grid.find_all('@');
            List<Point> ending_poss = grid.find_all('S');
            for (Point start : starting_poss) {
                Map<Point, Integer> distances = grid.dijkstra(start);

                for (Point ending : ending_poss) {
                    if (distances.containsKey(ending)) {
                        sum += distances.get(ending);
                        break;
                    }
                }
            }

            prod *= sum;
        }


        return String.valueOf(prod);
    }

    public String part2() {
        List<Grid<Character>> grids = getInput();
        long prod = 1;
        for (Grid<Character> grid: grids) {
            for (Point p : grid.getPoints()) {
                if (grid.get(p).equals('#')) {
                    grid.set(p, null);
                }
            }
            List<Point> starting_poss = grid.find_all('@');
            List<Point> ending_poss = grid.find_all('S');

            long steps = aStar(starting_poss,ending_poss,grid);
            prod *= steps;

        }


        return String.valueOf(prod);
    }


    private long aStar(List<Point> starting_poss, List<Point> ending_poss, Grid<Character> grid) {
        Map<List<Point>, Long> distances = new HashMap<>();

        PriorityQueue<List<Point>> queue = new PriorityQueue<>(
                Comparator.comparingLong(p -> distances.get(p) + heuristic(p, ending_poss))
        );

        distances.put(starting_poss, 0L);
        queue.add(starting_poss);

        while (!queue.isEmpty()) {
            List<Point> current = queue.poll();
            long distance = distances.get(current);

            if (ending_poss.containsAll(current)) {
                return distance;
            }

            for (int[] dir : Grid.DIRECTIONS) {
                List<Point> next = new ArrayList<>();
                boolean progress = false;

                for (Point p : current) {
                    Point n = new Point(p.x + dir[0], p.y + dir[1]);

                    if (grid.get(n) != null) {
                        next.add(n);
                        progress = true;
                    } else {
                        next.add(p);
                    }
                }

                if (!progress) {
                    continue;
                }

                if (distances.containsKey(next) && distances.get(next) <= distance + 1) {
                    continue;
                }

                distances.put(next, distance + 1);
                queue.add(next);
            }
        }

        return -1;
    }

    private long heuristic(List<Point> positions, List<Point> endings) {
        long result = 0;

        for (Point p : positions) {
            int min = Integer.MAX_VALUE;

            for (Point end : endings) {
                int distance = Math.abs(p.x - end.x) + Math.abs(p.y - end.y);
                min = Math.min(min, distance);
            }

            result = Math.max(result, min);
        }

        return result;
    }


}