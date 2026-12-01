package nl.jtepoel.AOC.year2026.day1;


import java.util.List;

import nl.jtepoel.AOC.utils.FrequencySet;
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
        List<Integer> input = utils.getNumbers(Utils.LOCSRC + "/year2026/day1/input.txt");
        FrequencySet<Integer> frequencySet = new FrequencySet<>(input);

        List<Integer> ranking = frequencySet.getRanking();
        int a = ranking.get(0);
        int b = ranking.get(1);
        int c = ranking.get(2);

        return String.valueOf(a*b*c);

    }

    public String part2() {
        List<Integer> input = utils.getNumbers(Utils.LOCSRC + "/year2026/day1/input.txt");
        FrequencySet<Integer> frequencySet = new FrequencySet<>(input);

        List<Integer> ranking = frequencySet.getRanking();
        int a = ranking.get(ranking.size() - 1);
        int b = ranking.get(ranking.size() - 2);
        int c = ranking.get(ranking.size() - 3);
        return String.valueOf(a*b*c);

    }



}