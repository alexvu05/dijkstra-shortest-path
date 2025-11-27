package com.example.dijkstra.dto;

import lombok.Data;

import java.util.List;

@Data
public class GraphRequest {
    private String source;
    private String target;
    private GraphDTO graph;

    @Data
    public static class GraphDTO {
        private List<String> nodes;
        private List<EdgeDTO> edges;
    }

    @Data
    public static class EdgeDTO {
        private String from;
        private String to;
        private int cost;
    }
}
