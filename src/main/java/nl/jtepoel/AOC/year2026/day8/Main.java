package nl.jtepoel.AOC.year2026.day8;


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
        return utils.getLines(Utils.LOCSRC + "/year2026/day8/input.txt");
    }

    public String part1() {
        List<String> input = getInput();
        String seed = input.get(0).split(" ")[1];
        long password_start = Integer.parseInt(input.get(1).split(" ")[2]);
        long password_length = Integer.parseInt(input.get(2).split(" ")[2]);
        String password = "";
        for (long i = password_start; i < password_start + password_length; i++) {
            password += charAt(seed, i);
        }




        return password;

    }

    public String part2() {
        List<String> input = getInput();
        String seed = input.get(0).split(" ")[1];
        long password_start = Integer.parseInt(input.get(1).split(" ")[2]) + 100000000000000L;
        long password_length = Integer.parseInt(input.get(2).split(" ")[2]);
        String password = "";
        for (long i = password_start; i < password_start + password_length; i++) {
            password += charAt(seed, i);
        }




        return password;

    }

    private char charAt(String seed, long k) {
        if (k <= seed.length()) {
            return seed.charAt((int) (k - 1));
        }

        long offset = k - seed.length();
        long step = Math.round(Math.sqrt(2 * offset));

        long blockOffset = offset - step * (step - 1) / 2;
        long previous = 2 * step - blockOffset + 1;

        return charAt(seed, previous);
    }







}