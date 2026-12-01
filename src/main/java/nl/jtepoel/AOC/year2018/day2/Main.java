package nl.jtepoel.AOC.year2018.day2;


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

    public List<String> getInput() {
        return utils.getLines(Utils.LOCSRC + "/year2018/day2/input.txt");
    }

    public String part1() {
        List<String> input = getInput();
        int a = 0;
        int b = 0;



        for(String in: input) {
            FrequencySet<Character> frequencySet = new FrequencySet<>(in);
            List<Character> numbers3 = frequencySet.getNumbers(2);
            List<Character> numbers4 = frequencySet.getNumbers(3);

            if (!numbers3.isEmpty()) {
                a += 1;
            }

            if (!numbers4.isEmpty()) {
                b += 1;
            }
        }

        return String.valueOf(a*b);
    }

    public String part2() {
        List<String> input = getInput();

        for (int i = 0; i < input.size(); i++) {
            for (int j = i + 1; j < input.size(); j++) {
                int diff = diff(input.get(i), input.get(j));

                if (diff != -1) {
                    return input.remove(diff);
                }
            }
        }

        return String.valueOf(0);
    }


    private int diff(String a, String b) {
        char[] arr_a = a.toCharArray();
        char[] arr_b = b.toCharArray();
        int diff = 0;
        int index = -1;
        for (int i = 0; i < arr_a.length; i++) {
            if (arr_a[i] != arr_b[i]) {
                diff += 1;
                index = i;
            }

            if (diff > 1) {
                return -1;
            }
        }

        return index;
    }



}