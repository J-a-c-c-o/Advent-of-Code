package nl.jtepoel.AOC.year2026.day4;


import java.util.ArrayList;
import java.util.List;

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

    public List<String> getInput() {
        return utils.getLines(Utils.LOCSRC + "/year2026/day4/input.txt");
    }

    public String part1() {
        List<String> input = getInput();
        int sum = 0;

        for (String in : input) {
            int n = in.length();
            int fits = 0;

            for (int i = 1; i <= n; i++) {
                char[] pattern = new char[i];
                java.util.Arrays.fill(pattern, '?');

                boolean valid = true;

                for (int j = 0; j < n; j++) {
                    char c = in.charAt(j);
                    int k = j % i;

                    if (c == '?') continue;

                    if (pattern[k] == '?') {
                        pattern[k] = c;
                    } else if (pattern[k] != c) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    fits = i;
                    break;
                }
            }

            sum += fits;
        }

        return String.valueOf(sum);
    }

    public String part2() {
        String in = String.join("", getInput());
        int n = in.length();

        for (int i = 1; i <= n; i++) {
            char[] pattern = new char[i];
            java.util.Arrays.fill(pattern, '?');

            boolean valid = true;

            for (int j = 0; j < n; j++) {
                char c = in.charAt(j);
                int k = j % i;

                if (c == '?') continue;

                if (pattern[k] == '?') {
                    pattern[k] = c;
                } else if (pattern[k] != c) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                return String.valueOf(i);
            }
        }

        return String.valueOf(n);
    }


}