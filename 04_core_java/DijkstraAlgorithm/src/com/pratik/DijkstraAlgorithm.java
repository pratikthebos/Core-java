package com.pratik;


import java.util.*;

public class DijkstraAlgorithm {

    static class Edge {
        int node, weight;

        Edge(int node, int weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    public static void dijkstra(
            List<List<Edge>> graph, int source) {

        int n = graph.size();
        int[] distance = new int[n];

        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[source] = 0;

        PriorityQueue<Edge> pq =
            new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));

        pq.offer(new Edge(source, 0));

        while (!pq.isEmpty()) {
            Edge current = pq.poll();

            if (current.weight != distance[current.node]) {
                continue;
            }

            for (Edge edge : graph.get(current.node)) {
                int newDistance = current.weight + edge.weight;

                if (newDistance < distance[edge.node]) {
                    distance[edge.node] = newDistance;
                    pq.offer(new Edge(edge.node, newDistance));
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Node " + i + " : " +
                (distance[i] == Integer.MAX_VALUE
                    ? "Unreachable" : distance[i]));
        }
    }

    public static void main(String[] args) {
        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(new Edge(1, 4));
        graph.get(0).add(new Edge(2, 1));
        graph.get(2).add(new Edge(1, 2));
        graph.get(1).add(new Edge(3, 1));
        graph.get(2).add(new Edge(3, 5));
        graph.get(3).add(new Edge(4, 3));

        dijkstra(graph, 0);
    }
}
