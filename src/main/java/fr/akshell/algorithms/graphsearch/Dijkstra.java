package fr.akshell.algorithms.graphsearch;

import fr.akshell.structs.Vertex;
import fr.akshell.structs.Graph;
import lombok.experimental.UtilityClass;

import java.util.*;

@UtilityClass
public class Dijkstra {

    /**
     * Performs Dijkstra's algorithm on the given graph to find the shortest path
     * from the start vertex to the end vertex.
     * ref: <a href="https://en.wikipedia.org/wiki/Dijkstra%27s_algorithm">Dijkstra's_algorithm</a>
     * <code>
     * positive_infinity = float('inf')
     * def dijkstra(graph: dict, start: str, end: str):
     *     unvisited = set(graph.keys())
     *     predecessors = {}
     *     distances = {key: 0 if key == start else positive_infinity for key in graph}
     *     while unvisited:
     *         next_nearest = next_nearest_node(distances, unvisited)
     *         unvisited.discard(next_nearest)
     *         if next_nearest == end:
     *             return get_path(end, predecessors)
     *         for neighbor, distance in graph[next_nearest].items():
     *             if neighbor in unvisited:
     *                 new_distance = distances[next_nearest] + distance
     *                 if new_distance < distances[neighbor]:
     *                     distances[neighbor] = new_distance
     *                     predecessors[neighbor] = next_nearest
     * </code>
     * @param graph adjacency list of the graph
     * @param start   source vertex
     * @param end  destination vertex
     * @return Path from the source node to the destination node in Dijkstra's algorithm
     */
    public static <T> List<T> dijkstra(Graph<T> graph, T start, T end) {
        Set<T> unvisited = new HashSet<>(graph.adjacency().keySet());
        Map<T, T> predecessors = new HashMap<>();
        Map<T, Integer> distances = new HashMap<>();
        for (T key : graph.adjacency().keySet()) {
            distances.put(key, key.equals(start) ? 0 : Integer.MAX_VALUE);
        }
        while (!unvisited.isEmpty()) {
            T nextNearest = nextNearestNode(distances, unvisited);
            if (nextNearest == null) {
                break; // No more reachable vertices
            }
            unvisited.remove(nextNearest);
            if (nextNearest.equals(end)) {
                return getPath(end, predecessors);
            }
            var neighbors = graph.getNeighbors(nextNearest);
            if (neighbors == null) {
                continue;
            }
            for (Vertex<T> neighbor : neighbors) {
                if (unvisited.contains(neighbor.edge())) {
                    int newDistance = distances.get(nextNearest) + neighbor.distance(); // Assuming all edges have a distance of 1
                    if (newDistance < distances.get(neighbor.edge())) {
                        distances.put(neighbor.edge(), newDistance);
                        predecessors.put(neighbor.edge(), nextNearest);
                    }
                }
            }
        }
        return List.of(); // Return an empty path if no path exists
    }

    /**
     * Retrieves the path from the source node to the destination node in Dijkstra's algorithm
     * by backtracking through the predecessor's dictionary.
     * The function starts from the destination node and iteratively looks up its predecessor until it reaches
     * the source node (which has no predecessor). The path is constructed in reverse order
     * and then reversed back to the correct order before being returned.
     * <code>
     * def get_path(dest, predecessors):
     *     path = []
     *     pred = dest
     *     while pred is not None:
     *         path.append(pred)
     *         pred = predecessors.get(pred, None)
     *     path.reverse()
     *     return path
     * </code>
     * @param dest destination vertex
     * @param predecessors predecessors map of each vertex to its predecessor in the path
     * @return Path from the source node to the destination node in Dijkstra's algorithm
     */
    private static <T> List<T> getPath(T dest, Map<T, T> predecessors) {
        List<T> path = new ArrayList<>();
        T pred = dest;
        while (pred != null) {
            path.add(pred);
            pred = predecessors.get(pred);
        }
        Collections.reverse(path);
        return path;
    }

    /**
     * Finds the next nearest node in the Dijkstra's algorithm by iterating through the unvisited nodes and comparing their distances from the source node.
     * def next_nearest_node(distances, unvisited):
     *     min_dist = float("inf")
     *     next_nearest = None
     *     for v in unvisited:
     *         distance_so_far = distances[v]
     *         if distance_so_far < min_dist:
     *             min_dist = distance_so_far
     *             next_nearest = v
     *     return next_nearest
     *
     * @param distances map of each vertex to its distance from the source node
     * @param unvisited set of unvisited vertices
     * @return Next nearest node in the Dijkstra's algorithm
     */
    private static <T> T nextNearestNode(Map<T, Integer> distances, Set<T> unvisited) {
        int minDist = Integer.MAX_VALUE;
        T nextNearest = null;
        for (T v : unvisited) {
            int distanceSoFar = distances.getOrDefault(v, Integer.MAX_VALUE);
            if (distanceSoFar < minDist) {
                minDist = distanceSoFar;
                nextNearest = v;
            }
        }
        return nextNearest;
    }
}
