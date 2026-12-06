package nl.jtepoel.AOC.year2026.day6;


import java.util.*;

import com.microsoft.z3.Expr;
import nl.jtepoel.AOC.utils.Graph;
import nl.jtepoel.AOC.utils.Node;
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
        return utils.getLines(Utils.LOCSRC + "/year2026/day6/input.txt");
    }

    public String part1() {
        List<String> lines = getInput();
        Graph graph = new Graph();

        for (String line : lines) {
            String[] split = line.split("-", 2);

            Node base = getOrCreateNode(graph, split[0]);

            for (String id : split[1].split(",")) {
                Node connected = getOrCreateNode(graph, id);

                if (!base.getConnected().contains(connected)) {
                    graph.addEdge(base, connected, 1);
                }
            }
        }

        int diameter = graph.diameter();
//        graph.visualize(false, true);

        for (Node node: graph.getNodes()) {
            Map<Node, Integer> distances = graph.getDistances(node);
            int max = -1;
            for (int dist: distances.values()) {
                max =Math.max(max, dist);
            }

            if (max == diameter/2) {
                return node.getName();
            }
        }



        return "";
    }

    public String part2() {
        List<String> lines = getInput();
        Graph graph = new Graph();

        for (String line : lines) {
            String[] split = line.split("-", 2);

            Node base = getOrCreateNode(graph, split[0]);

            for (String id : split[1].split(",")) {
                Node connected = getOrCreateNode(graph, id);

                if (!base.getConnected().contains(connected)) {
                    graph.addEdge(base, connected, 1);
                }
            }
        }

        Map<Node, Graph.Coordinate> coordinates =
                graph.getCoordinates(
                        graph.getNode("1"), 47, 30,
                        graph.getNode("2"), 29, 59,
                        graph.getNode("3"), 56, 35
                );

        Node target = graph.getNode("2026");
        Graph.Coordinate result = coordinates.get(target);

        return result.x() + "," + result.y();
    }

    private Node getOrCreateNode(Graph graph, String name) {
        Node node = graph.getNode(name);

        if (node == null) {
            node = new Node(name);
            graph.addNode(node);
        }

        return node;
    }



}