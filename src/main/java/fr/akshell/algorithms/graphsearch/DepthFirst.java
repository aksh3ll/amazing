package fr.akshell.algorithms.graphsearch;

import fr.akshell.structs.Vertex;
import fr.akshell.structs.Graph;
import lombok.experimental.UtilityClass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.function.Predicate;

@UtilityClass
public class DepthFirst {
    private static final Logger LOGGER = LoggerFactory.getLogger(DepthFirst.class);

    /**
     * Performs a depth-first search on the given graph starting from the specified vertex.
     * The method uses a stack to explore the graph, diving as deep as possible along each branch before backtracking.
     * The visited vertices are stored in a list to maintain the order of visitation,
     * and the method returns a list of visited vertices in the order they were visited.
     * ref: <a href="https://en.wikipedia.org/wiki/Depth-first_search">Depth-first_search</a>
     *
     * @param graph adjacency list of the graph
     * @param start starting vertex
     * @return list of visited vertices in the order they were visited
     */
    public static <T> List<T> depthFirstSearch(Graph<T> graph, T start, Predicate<T> callback) {
        LOGGER.info("Searching for depth first search starting at {}", start);
        Deque<T> stack = new ArrayDeque<>();
        stack.push(start);
        List<T> visited = new ArrayList<>();
        while (!stack.isEmpty()) {
            T v = stack.removeLast();
            if (!visited.contains(v)) {
                visited.add(v);
                LOGGER.debug("DFS: Visiting vertex {}", v);
                if (callback != null && callback.test(v)) {
                    LOGGER.info("DFS: Callback condition met at vertex {}, stopping search", v);
                    break;
                }
                List<Vertex<T>> neighbors = graph.getNeighbors(v);
                if (neighbors != null) {
                    stack.addAll(neighbors.stream().map(Vertex::edge).toList());
                }
            }
        }
        return visited;
    }
}
