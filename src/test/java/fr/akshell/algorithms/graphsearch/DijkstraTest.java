package fr.akshell.algorithms.graphsearch;

import static fr.akshell.algorithms.graphsearch.Dijkstra.dijkstra;
import static org.assertj.core.api.Assertions.assertThat;

import fr.akshell.structs.Vertex;
import fr.akshell.structs.Graph;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
class DijkstraTest {

    @Test
    void givenGraph_whenDijkstra_thenShortestPathIsFound() {
        // Given
        Graph<String> graph = new Graph<>(Map.of(
                "A", List.of(Vertex.of("B", 1), Vertex.of("C", 4)),
                "B", List.of(Vertex.of("D", 2), Vertex.of("E", 5)),
                "C", List.of(Vertex.of("E", 1)),
                "D", List.of(),
                "E", List.of()
        ));

        // When
        var shortestPath = dijkstra(graph, "A", "E");

        // Then
        assertThat(shortestPath).containsExactly("A", "C", "E");
    }
}