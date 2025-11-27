package com.example.dijkstra.controller;

import com.example.dijkstra.dto.GraphRequest;
import com.example.dijkstra.DijkstraService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/graph")
public class GraphController {

    private final DijkstraService dijkstraService;

    public GraphController(DijkstraService dijkstraService) {
        this.dijkstraService = dijkstraService;
    }

    @PostMapping("/path")
    public ResponseEntity<?> findPath(@RequestBody GraphRequest request) {

        if (request.getGraph() == null ||
            request.getGraph().getNodes() == null ||
            request.getGraph().getNodes().isEmpty()) {
            return ResponseEntity.badRequest().body("Graph is empty");
        }

        try {
            // Build Graph for Dijkstra
            DijkstraService.Graph graph = new DijkstraService.Graph();

            for (String node : request.getGraph().getNodes()) {
                graph.addNode(node);
            }

            for (GraphRequest.EdgeDTO e : request.getGraph().getEdges()) {
                graph.addEdge(e.getFrom(), e.getTo(), e.getCost());
            }

            // Run Dijkstra
            DijkstraService.Result result = dijkstraService.shortestPath(
                    graph,
                    request.getSource(),
                    request.getTarget()
            );

            return ResponseEntity.ok(result);

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
