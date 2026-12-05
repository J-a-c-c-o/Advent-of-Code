package nl.jtepoel.AOC.year2026.day5;


import java.util.*;

import nl.jtepoel.AOC.utils.Pair;
import nl.jtepoel.AOC.utils.Permutation;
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
        String[] lines = utils.getLines(Utils.LOCSRC + "/year2026/day5/input.txt").getFirst().split("\s+");
        List<String> lines_list = new ArrayList<>(List.of(lines));
        return lines_list;
    }

    public String part1() {
        List<String> input = getInput();

        Set<Long> nums = new HashSet<>();
        Set<Pair<Long, Integer>> pairs = new HashSet<>();
        Queue<Pair<Long, Integer>> queue = new ArrayDeque<>();

        pairs.add(new Pair<Long, Integer>(0L,0));
        queue.add(new Pair<Long, Integer>(0L,0));


        while (!queue.isEmpty()) {
            Pair<Long, Integer> equation = queue.poll();
            if (equation.y >= 3) {
                continue;
            }

            for (String button : input) {
                String sub = button.substring(1, button.length() - 1);

                long next = applyButton(equation.x, sub, true);
                Pair<Long, Integer> next_pair = new Pair<>(next, equation.y + 1);
                if (pairs.add(next_pair)) {
                    nums.add(next);
                    queue.add(next_pair);
                }
            }
        }

        long sum = 0;
        for (long num : nums) {
            sum += num;
        }

        return String.valueOf(sum);
    }

    public String part2() {
        List<String> input = getInput();

        Set<Long> nums = new HashSet<>();
        Queue<Long> queue = new ArrayDeque<>();

        nums.add(0L);
        queue.add(0L);

        while (!queue.isEmpty()) {
            long equation = queue.poll();

            for (String button : input) {
                String sub = button.substring(1, button.length() - 1);

                long next = applyButton(equation, sub, true);

                if (nums.add(next)) {
                    queue.add(next);
                }
            }
        }

        long sum = 0;
        for (long num : nums) {
            sum += num;
        }

        return String.valueOf(sum);
    }

    private long applyButton(long equation, String sub, boolean part2) {

        if (sub.equals("oct")) {
            long next = Long.parseLong(Long.toOctalString(equation));
            return next <= 9999 || !part2 ? next : equation;
        }

        if (sub.equals("bksp")) {
            return equation / 10;
        }

        String[] split = sub.split("->");

        if (split.length == 2) {
            String result = String.valueOf(equation)
                    .replace(split[0], split[1]);

            long next = Long.parseLong(result);
            return next <= 9999 || !part2 ? next : equation;
        }

        if (sub.startsWith("*")) {
            long next = equation * Long.parseLong(sub.substring(1));
            return next <= 9999 || !part2 ? next : equation;
        }

        if (sub.startsWith("/")) {
            return equation / Long.parseLong(sub.substring(1));
        }

        long next = equation == 0
                ? Long.parseLong(sub)
                : Long.parseLong(equation + sub);

        return next <= 9999 || !part2 ? next : equation;
    }



}