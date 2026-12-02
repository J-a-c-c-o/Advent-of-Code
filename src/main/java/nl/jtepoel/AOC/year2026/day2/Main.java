package nl.jtepoel.AOC.year2026.day2;


import java.util.HashMap;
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
        return utils.getLines(Utils.LOCSRC + "/year2026/day2/input.txt");
    }

    public String part1() {
        String line = getInput().getFirst();
        line = "r" + line;
        HashMap<Character, Integer> order = new HashMap<>();
        order.put('r', 1);
        order.put('o', 2);
        order.put('y', 3);
        order.put('g', 4);
        order.put('b', 5);
        order.put('v', 6);
        char[] chars = line.toCharArray();
        int sum = 0;
        for (int i = 0; i < chars.length-1; i++) {
            int distance =  order.get(chars[i+1]) - order.get(chars[i])  % 6;
            if (distance <= 0) {
                distance += 6;
            }

            sum += distance;
        }

        return String.valueOf(sum);


    }

    public String part2() {
        String line = getInput().getFirst();
        line = "r" + line;
        HashMap<Character, Integer> order = new HashMap<>();
        order.put('r', 1);
        order.put('o', 2);
        order.put('y', 3);
        order.put('g', 4);
        order.put('b', 5);
        order.put('v', 6);
        int sum = 0;
        char current = 'r';
        while (true) {
            int max = -1;
            char m_char = 'r';

            String ch = "" + current;
            line = line.replaceFirst(ch, "");

            if (line.isEmpty()) {
                break;
            }

            for (Character c : order.keySet()) {
                if (!line.contains(c.toString())) {
                    continue;
                }
                int distance = order.get(current) - order.get(c) % 6;
                if (distance <= 0) {
                    distance += 6;
                }

                if (distance > max) {
                    max = distance;
                    m_char = c;
                }


            }

            sum += max;
            current = m_char;



        }

        return String.valueOf(sum);
    }



}