package fr.akshell.structs;

import java.util.*;
import java.util.stream.Collectors;

public record Graph<T>(Map<T, List<Vertex<T>>> adjacency) {
    public enum Direction {
        UP(Vector2D.of(0, -1)),
        RIGHT(Vector2D.of(1, 0)),
        DOWN(Vector2D.of(0, 1)),
        LEFT(Vector2D.of(-1, 0));

        final Vector2D vector;

        Direction(Vector2D vector) {
            this.vector = vector;
        }
    }

    public static Graph<Point> of(Grid grid, char wall) {
        Map<Vector2D, Point> points = grid.stream()
                .filter(p -> !String.valueOf(wall).equals(p.name()))
                .collect(Collectors.toMap(Point::position, p -> p));
        return new Graph<>(
                points.values().stream()
                        .map(edge -> Map.entry(
                                edge,
                                Arrays.stream(Direction.values())
                                        .map(dir -> Vertex.of(points.get(edge.position().translate(dir.vector)), 1))
                                        .filter(v -> v.edge() != null)
                                        .toList())
                        )
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))
        );
    }

    public List<Vertex<T>> getNeighbors(T edge) {
        return adjacency.get(edge);
    }

    /*
    * Reduces the graph by merging vertices that have only two neighbors and are not walls ('.').
    * But only vertically and horizontally. It needs to avoid merging corners.
    *
     */
    public Graph<T> reduce() {
        Map<T, List<Vertex<T>>> reducedAdjacency = new HashMap<>();
        for (var entry : adjacency.entrySet()) {
            reducedAdjacency.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }

        boolean changed;
        do {
            changed = false;

            for (var entry : new ArrayList<>(reducedAdjacency.entrySet())) {
                T edge = entry.getKey();
                List<Vertex<T>> neighbors = entry.getValue();

                if (!(edge instanceof Point(String name, Vector2D position))
                        || !".".equals(name) || neighbors == null || neighbors.size() != 2) {
                    continue;
                }

                Vertex<T> first = neighbors.get(0);
                Vertex<T> second = neighbors.get(1);
                if (!(first.edge() instanceof Point p1) || !(second.edge() instanceof Point p2)
                        || !arePointAligned(position, p1, p2)) {
                    continue;
                }

                int mergedDistance = first.distance() + second.distance();
                reconnect(reducedAdjacency, first.edge(), edge, second.edge(), mergedDistance);
                reconnect(reducedAdjacency, second.edge(), edge, first.edge(), mergedDistance);
                reducedAdjacency.remove(edge);

                changed = true;
                break;
            }
        } while (changed);

        return new Graph<>(reducedAdjacency);
    }

    private boolean arePointAligned(Vector2D position, Point p1, Point p2) {
        return (p1.position().x() == position.x() && p2.position().x() == position.x()) //  Aligned vertically
        || (p1.position().y() == position.y() && p2.position().y() == position.y()); // Aligned horizontally
    }

    private void reconnect(Map<T, List<Vertex<T>>> graph, T from, T removed, T to, int distance) {
        List<Vertex<T>> currentNeighbors = graph.get(from);
        if (currentNeighbors == null) {
            return;
        }

        List<Vertex<T>> updated = new ArrayList<>();
        int bestDistance = distance;
        for (Vertex<T> neighbor : currentNeighbors) {
            if (Objects.equals(neighbor.edge(), removed)) {
                continue;
            }
            if (Objects.equals(neighbor.edge(), to)) {
                bestDistance = Math.min(bestDistance, neighbor.distance());
                continue;
            }
            updated.add(neighbor);
        }

        if (!Objects.equals(from, to)) {
            updated.add(Vertex.of(to, bestDistance));
        }
        graph.put(from, updated);
    }

    /**
     * print adjacency list as line for each entry like: <T>: (neighbor1, neighbor2, ...)
     * @return a String representation of the adjacency list.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        adjacency.forEach((key, value) -> sb.append(key).append(" -> (").append(String.join(", ", value.stream().map(Vertex::toString).toList())).append(")\n"));
        return sb.toString();
    }
}
