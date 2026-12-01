package nl.jtepoel.AOC.year2018.day1;


import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    public String part1() {
        List<Integer> input = utils.getNumbers(Utils.LOCSRC + "/year2018/day1/input.txt");
        int sum = 0;
        for (Integer num: input) {
            sum += num;
        }

        return String.valueOf(sum);
    }

    public String part2() {
        List<Integer> input = utils.getNumbers(Utils.LOCSRC + "/year2018/day1/input.txt");
        Set<Integer> integers = new HashSet<>();
        int sum = 0;
        while (true) {
            for (Integer num: input) {
                sum += num;
                if (integers.contains(sum)) {
                    return String.valueOf(sum);
                }
                integers.add(sum);
            }
        }
    }



}