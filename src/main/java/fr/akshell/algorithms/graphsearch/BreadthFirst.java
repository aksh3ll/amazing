package fr.akshell.algorithms.graphsearch;

import fr.akshell.structs.Vertex;
import fr.akshell.structs.Graph;
import lombok.experimental.UtilityClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.function.Predicate;

@UtilityClass
public class BreadthFirst {
    private static final Logger LOGGER = LoggerFactory.getLogger(BreadthFirst.class);
    /**
     * Performs a breadth-first search on the given graph starting from the specified vertex.
     * The method uses a queue to explore the graph level by level,
     * ensuring that all vertices at the current depth are visited before moving on to the next level.
     * The visited vertices are stored in a set to avoid processing the same vertex multiple times,
     * and the method returns a list of visited vertices in the order they were visited.
     * ref: <a href="https://en.wikipedia.org/wiki/Breadth-first_search">Breadth-first_search</a>
     *
     * @param graph adjacency list of the graph
     * @param start starting vertex
     * @return list of visited vertices in the order they were visited
     */
    public static <T> List<T> breadthFirstSearch(Graph<T> graph, T start, Predicate<T> callback) {
        LOGGER.info("Searching for breadth first search starting at {}", start);
        Queue<T> queue = new ArrayDeque<>();
        List<T> visited = new ArrayList<>();
        queue.add(start);
        while (!queue.isEmpty()) {
            T curr = queue.poll();
            LOGGER.debug("BFS: Visiting vertex {}", curr);
            visited.add(curr);
            if (callback != null && callback.test(curr)) {
                LOGGER.info("BFS: Callback condition met at vertex {}, stopping search", curr);
                break;
            }
            var neighbors = graph.getNeighbors(curr);
            if (neighbors == null) {
                continue;
            }
            for (Vertex<T> neighbor : graph.getNeighbors(curr)) {
                if (!visited.contains(neighbor.edge()) && !queue.contains(neighbor.edge())) {
                    queue.add(neighbor.edge());
                }
            }
        }
        return visited;
    }
}
