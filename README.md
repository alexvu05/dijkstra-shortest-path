# Dijkstra Shortest Path API

**High-performance shortest path service with self-implemented Dijkstra (O(E log V))**

> **Tech Stack**: Java 17+, Spring Boot 4.0.0

## Features

- Self-implemented Dijkstra using `PriorityQueue` → **O(E log V)**
- No external pathfinding/graph libraries (JGraphT, Guava, etc.)

## Quick Start

```bash
# Clone & run
git clone https://github.com/alexvu05/dijkstra-shortest-path.git
cd dijkstra-shortest-path

# Run with Maven
./mvnw spring-boot:run
# or
./mvnw clean package && java -jar target/dijkstra-0.0.1-SNAPSHOT.jar
```
