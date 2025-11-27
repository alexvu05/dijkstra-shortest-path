package com.example.dijkstra;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DijkstraService {

    static class Edge {
        String to;
        int cost;

        Edge(String to, int cost) {
            this.to = to;
            this.cost = cost;
        }
    }

    static class Graph {
        Map<String, List<Edge>> adj = new HashMap<>();

        void addNode(String node) {
            adj.putIfAbsent(node, new ArrayList<>());
        }

        void addEdge(String from, String to, int cost) {
            adj.putIfAbsent(from, new ArrayList<>());
            adj.get(from).add(new Edge(to, cost));
        }

        boolean hasNode(String node) {
            return adj.containsKey(node);
        }

        boolean isEmpty() {
            return adj.isEmpty();
        }
    }

    static class Result {
        int distance;
        List<String> path;

        Result(int distance, List<String> path) {
            this.distance = distance;
            this.path = path;
        }
    }

    public static Result shortestPath(Graph graph, String source, String target) {
        if (graph.isEmpty()) {
            throw new RuntimeException("Graph is empty");
        }
        if (!graph.hasNode(source) || !graph.hasNode(target)) {
            throw new RuntimeException("Node does not exist");
        }

        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>(Map.Entry.comparingByValue());

        for (String node : graph.adj.keySet()) dist.put(node, Integer.MAX_VALUE);
        dist.put(source, 0);
        pq.offer(new AbstractMap.SimpleEntry<>(source, 0));

        while (!pq.isEmpty()) {
            Map.Entry<String, Integer> cur = pq.poll();
            String u = cur.getKey();
            int d = cur.getValue();

            if (d > dist.get(u)) continue;
            if (u.equals(target)) break;

            for (Edge e : graph.adj.get(u)) {
                int newDist = dist.get(u) + e.cost;
                if (newDist < dist.get(e.to)) {
                    dist.put(e.to, newDist);
                    prev.put(e.to, u);
                    pq.offer(new AbstractMap.SimpleEntry<>(e.to, newDist));
                }
            }
        }

        if (dist.get(target) == Integer.MAX_VALUE) {
            throw new RuntimeException("No path");
        }

        List<String> path = new ArrayList<>();
        for (String at = target; at != null; at = prev.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);

        return new Result(dist.get(target), path);
    }
}

