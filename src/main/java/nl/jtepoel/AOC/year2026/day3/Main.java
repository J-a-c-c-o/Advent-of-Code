package nl.jtepoel.AOC.year2026.day3;


import java.util.List;

import nl.jtepoel.AOC.utils.Grid;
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

    public Grid<Character> getInput() {
        List<String> lines = utils.getLines(Utils.LOCSRC + "/year2026/day3/input.txt");
        return utils.getGrids(lines).getFirst();
    }

    public String part1() {
        Grid<Character> grid = getInput();
        int maxX = grid.getMaxX();
        int maxY = grid.getMaxY();

        int sum = 0;
        for (int x = 0; x <= maxX; x++) {
            for (int y = 0; y <= maxY; y++) {
                if (grid.get(x, y) != '#') continue;
                for (int rib = 1; rib <= Math.min(maxX - x, maxY - y) ; rib++) {
                    char a = grid.get(x,y);
                    char b = grid.get(x,y+rib);
                    char c = grid.get(x+rib,y+rib);
                    char d = grid.get(x+rib,y);
                    if (a == '#' && b == '#' && c == '#' && d == '#') {
                        sum += 1;
                    }
                }
            }
        }
        return "" + sum;
    }

    public String part2() {
        Grid<Character> grid = getInput();
        int maxX = grid.getMaxX();
        int maxY = grid.getMaxY();

        long sum = 0;

        for (int x = 0; x <= maxX; x++) {
            for (int y = 0; y <= maxY; y++) {
                if (grid.get(x, y) != '#') continue;

                for (int dx = -maxX; dx <= maxX; dx++) {
                    for (int dy = -maxY; dy <= maxY; dy++) {
                        if (dx == 0 && dy == 0) continue;

                        int bx = x + dx;
                        int by = y + dy;

                        int cx = x - dy;
                        int cy = y + dx;

                        int ex = x + dx - dy;
                        int ey = y + dy + dx;

                        if (bx < 0 || bx > maxX || by < 0 || by > maxY ||
                                cx < 0 || cx > maxX || cy < 0 || cy > maxY ||
                                ex < 0 || ex > maxX || ey < 0 || ey > maxY)
                            continue;

                        if (grid.get(bx, by) == '#' && grid.get(cx, cy) == '#' && grid.get(ex, ey) == '#') {
                            sum++;
                        }
                    }
                }
            }
        }

        return String.valueOf(sum / 4);
    }




}