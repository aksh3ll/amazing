package fr.akshell.algorithms.graphsearch;

import static fr.akshell.algorithms.graphsearch.BreadthFirst.breadthFirstSearch;
import static org.assertj.core.api.Assertions.assertThat;

import fr.akshell.structs.Vertex;
import fr.akshell.structs.Graph;
import java.util.function.Predicate;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class BreadthFirstTest {
    private static final Vertex<String> VB = Vertex.of("B", 1);
    private static final Vertex<String> VC = Vertex.of("C", 1);
    private static final Vertex<String> VD = Vertex.of("D", 1);
    private static final Vertex<String> VE = Vertex.of("E", 1);
    private static final Vertex<String> VF = Vertex.of("F", 1);
    private static final Vertex<String> VG = Vertex.of("G", 1);

    @Test
    void givenGraph_whenBreadthFirstSearch_thenAllVerticesAreVisited() {
        // Given
        Graph<String> graph = new Graph<>(Map.of(
                "A", List.of(VB, VC),
                "B", List.of(VD, VE),
                "C", List.of(VF, VG)
        ));

        // When
        var visited = breadthFirstSearch(graph, "A", null);

        // Then
        assertThat(visited).containsExactly("A", "B", "C", "D", "E", "F", "G");
    }

    @Test
    void givenGraph_whenBreadthFirstSearchWithCallback_thenAllVerticesAreVisited() {
        // Given
        Graph<String> graph = new Graph<>(Map.of(
                "A", List.of(VB, VC),
                "B", List.of(VD, VE),
                "C", List.of(VF, VG)
        ));
        var callback = (Predicate<String>) v -> v.equals("E");

        // When
        var visited = breadthFirstSearch(graph, "A", callback);

        // Then
        assertThat(visited).containsExactly("A", "B", "C", "D", "E");
    }
}
