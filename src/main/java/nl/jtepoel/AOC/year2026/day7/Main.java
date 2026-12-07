package nl.jtepoel.AOC.year2026.day7;


import java.util.*;

import com.microsoft.z3.Expr;
import nl.jtepoel.AOC.utils.Pair;
import nl.jtepoel.AOC.utils.Utils;
import nl.jtepoel.AOC.utils.evaluator.Evaluator;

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
        return utils.getLines(Utils.LOCSRC + "/year2026/day7/input.txt");
    }

    record Constraint(
            Commands type,
            String first,
            String second,
            String third,
            long x,
            long y
    ) {}

    public String part1() {
        List<String> input = getInput();
        List<Constraint> commands = new ArrayList<>();

        for (String line : input) {
            String[] split = line.split("\\s+");

            String name = split[0];

            switch (split[2]) {
                case "at" -> {
                    String[] cords = split[3].split(",");

                    commands.add(new Constraint(
                            Commands.AT,
                            name, null, null,
                            Long.parseLong(cords[0]),
                            Long.parseLong(cords[1])
                    ));
                }

                case "between" -> {
                    commands.add(new Constraint(
                            Commands.BETWEEN,
                            name, split[5], split[3],
                            0, 0
                    ));
                }

                default -> {
                    String[] offset = split[2].split(",");

                    commands.add(new Constraint(
                            Commands.RELATIVE,
                            split[4], name, null,
                            Long.parseLong(offset[0]),
                            Long.parseLong(offset[1])
                    ));
                }
            }
        }

        return solve("SHOVEL", commands);
    }

    enum Commands {
        AT,
        BETWEEN,
        RELATIVE
    }



    public String part2() {
        List<String> input = getInput();
        List<Constraint> commands = new ArrayList<>();

        for (String line : input) {
            String[] split = line.split("\\s+");

            String name = split[0];

            switch (split[2]) {
                case "at" -> {
                    String[] cords = split[3].split(",");

                    commands.add(new Constraint(
                            Commands.AT,
                            name, null, null,
                            Long.parseLong(cords[0]),
                            Long.parseLong(cords[1])
                    ));
                }

                case "between" -> {
                    commands.add(new Constraint(
                            Commands.BETWEEN,
                            name, split[5], split[3],
                            0, 0
                    ));
                }

                default -> {
                    String[] offset = split[2].split(",");

                    commands.add(new Constraint(
                            Commands.RELATIVE,
                            split[4], name, null,
                            Long.parseLong(offset[0]),
                            Long.parseLong(offset[1])
                    ));
                }
            }
        }

        return solve("X", commands);
    }




    public String solve(String target, List<Constraint> commands) {
        StringBuilder sb = new StringBuilder();

        for (Constraint c : commands) {
            switch (c.type()) {
                case AT -> {
                    sb.append("""
                        X%s:DOUBLE == %s &&
                        Y%s:DOUBLE == %s &&
                        """.formatted(c.first(), c.x(), c.first(), c.y()));
                }

                case RELATIVE -> {
                    sb.append("""
                        X%s:DOUBLE == X%s:DOUBLE + %s &&
                        Y%s:DOUBLE == Y%s:DOUBLE + %s &&
                        """.formatted(
                            c.second(), c.first(), c.x(),
                            c.second(), c.first(), c.y()
                    ));
                }

                case BETWEEN -> {
                    sb.append("""
                        2 * X%s:DOUBLE == X%s:DOUBLE + X%s:DOUBLE &&
                        2 * Y%s:DOUBLE == Y%s:DOUBLE + Y%s:DOUBLE &&
                        """.formatted(
                            c.first(), c.second(), c.third(),
                            c.first(), c.second(), c.third()
                    ));
                }
            }
        }

        String sat_string = sb.substring(0, sb.length()-4);

        Evaluator evaluator = new Evaluator();


        HashMap<String, Expr> variable = evaluator.evaluate(sat_string, null, null);



        return variable.get("X" + target).toString() + "," + variable.get("Y" + target).toString();

    }




}