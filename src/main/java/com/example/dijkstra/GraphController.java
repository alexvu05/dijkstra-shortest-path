package com.example.dijkstra;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/graph")
public class GraphController {

    @PostMapping("/path")
    public Map<String, Object> findPath(@RequestBody Map<String, String> body) {
        String source = body.get("source");
        String target = body.get("target");

        Dijkstra.Graph g = new Dijkstra.Graph();
        for (String n : List.of("A","B","C","D","E")) g.addNode(n);

        g.addEdge("A","B",4);
        g.addEdge("A","C",2);
        g.addEdge("C","B",1);
        g.addEdge("B","D",5);
        g.addEdge("C","D",8);
        g.addEdge("C","E",10);
        g.addEdge("D","E",2);

        Dijkstra.Result result = Dijkstra.shortestPath(g, source, target);

        Map<String, Object> response = new HashMap<>();
        response.put("distance", result.distance);
        response.put("path", result.path);

        return response;
    }
}
