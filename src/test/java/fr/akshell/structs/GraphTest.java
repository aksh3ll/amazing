package fr.akshell.structs;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class GraphTest {

    @Test
    void givenGrid_whenOf_thenGraphIsCreated() {
        // Given
        String input = """
        ######
        #....#
        #.##.#
        #.#..#
        ######
        """;
        Grid grid = Grid.of(input);
        char wall = '#';

        // When
        Graph<Point> graph = Graph.of(grid, wall);

        // Then
        Map<String, Point> expectedEdges = Map.of(
                "1,1", Point.of(".", 1, 1), "1,2", Point.of(".", 1, 2),
                "1,3", Point.of(".", 1, 3), "2,1", Point.of(".", 2, 1),
                "3,1", Point.of(".", 3, 1), "3,3", Point.of(".", 3, 3),
                "4,1", Point.of(".", 4, 1), "4,2", Point.of(".", 4, 2),
                "4,3", Point.of(".", 4, 3));
        Map<Point, List<Vertex<Point>>> expectedAdjacency = Map.of(
                expectedEdges.get("1,1"), List.of(
                        Vertex.of(expectedEdges.get("2,1"), 1), Vertex.of(expectedEdges.get("1,2"), 1)),
                expectedEdges.get("1,2"), List.of(
                        Vertex.of(expectedEdges.get("1,1"), 1), Vertex.of(expectedEdges.get("1,3"), 1)),
                expectedEdges.get("1,3"), List.of(Vertex.of(expectedEdges.get("1,2"), 1)),
                expectedEdges.get("2,1"), List.of(
                        Vertex.of(expectedEdges.get("3,1"), 1), Vertex.of(expectedEdges.get("1,1"), 1)),
                expectedEdges.get("3,1"), List.of(
                        Vertex.of(expectedEdges.get("4,1"), 1), Vertex.of(expectedEdges.get("2,1"), 1)),
                expectedEdges.get("3,3"), List.of(
                        Vertex.of(expectedEdges.get("4,3"), 1)),
                expectedEdges.get("4,1"), List.of(
                        Vertex.of(expectedEdges.get("4,2"), 1), Vertex.of(expectedEdges.get("3,1"), 1)),
                expectedEdges.get("4,2"), List.of(
                        Vertex.of(expectedEdges.get("4,1"), 1), Vertex.of(expectedEdges.get("4,3"), 1)),
                expectedEdges.get("4,3"), List.of(
                        Vertex.of(expectedEdges.get("4,2"), 1), Vertex.of(expectedEdges.get("3,3"), 1))
        );

        assertThat(graph)
                .isNotNull()
                .extracting(Graph::adjacency)
                .isEqualTo(expectedAdjacency);
    }

    @Test
    void givenGridNoBorders_whenOf_thenGraphIsCreated() {
        // Given
        String input = """
        ....
        .##.
        .#..
        """;
        Grid grid = Grid.of(input);
        char wall = '#';

        // When
        Graph<Point> graph = Graph.of(grid, wall);

        // Then
        Map<String, Point> expectedEdges = Map.of(
                "0,0", Point.of(".", 0, 0), "1,0", Point.of(".", 1, 0),
                "2,0", Point.of(".", 2, 0), "3,0", Point.of(".", 3, 0),
                "0,1", Point.of(".", 0, 1), "3,1", Point.of(".", 3, 1),
                "0,2", Point.of(".", 0, 2), "2,2", Point.of(".", 2, 2),
                "3,2", Point.of(".", 3, 2));
        Map<Point, List<Vertex<Point>>> expectedAdjacency = Map.of(
                expectedEdges.get("0,0"), List.of(
                        Vertex.of(expectedEdges.get("1,0"), 1), Vertex.of(expectedEdges.get("0,1"), 1)),
                expectedEdges.get("1,0"), List.of(
                        Vertex.of(expectedEdges.get("0,0"), 1), Vertex.of(expectedEdges.get("2,0"), 1)),
                expectedEdges.get("2,0"), List.of(
                        Vertex.of(expectedEdges.get("1,0"), 1), Vertex.of(expectedEdges.get("3,0"), 1)),
                expectedEdges.get("3,0"), List.of(
                        Vertex.of(expectedEdges.get("2,0"), 1), Vertex.of(expectedEdges.get("3,1"), 1)),
                expectedEdges.get("0,1"), List.of(
                        Vertex.of(expectedEdges.get("0,0"), 1), Vertex.of(expectedEdges.get("0,2"), 1)),
                expectedEdges.get("3,1"), List.of(
                        Vertex.of(expectedEdges.get("3,0"), 1), Vertex.of(expectedEdges.get("3,2"), 1)),
                expectedEdges.get("0,2"), List.of(Vertex.of(expectedEdges.get("0,1"), 1)),
                expectedEdges.get("2,2"), List.of(Vertex.of(expectedEdges.get("3,2"), 1)),
                expectedEdges.get("3,2"), List.of(
                        Vertex.of(expectedEdges.get("3,1"), 1), Vertex.of(expectedEdges.get("2,2"), 1))
        );
        assertThat(graph)
                .isNotNull()
                .extracting(Graph::adjacency)
                .usingRecursiveComparison()
                .withEqualsForType((actual, expected) -> {
                    if (actual == expected) return true;
                    if (actual == null || expected == null) return false;
                    return new HashSet<Object>(actual).equals(new HashSet<Object>(expected));
                }, List.class)
                .isEqualTo(expectedAdjacency);
    }

    @Test
    void givenGrid_whenToString_thenStringIsCreated() {
        // Given
        String input = """
                ....
                .##.
                .#..
                """;
        Grid grid = Grid.of(input);
        char wall = '#';

        // When
        Graph<Point> graph = Graph.of(grid, wall);
        String result = graph.toString();

        // Then
        assertThat(result).hasToString("""
                {".", [0,0]} -> (<{".", [1,0]}: 1>, <{".", [0,1]}: 1>)
                {".", [1,0]} -> (<{".", [2,0]}: 1>, <{".", [0,0]}: 1>)
                {".", [0,1]} -> (<{".", [0,0]}: 1>, <{".", [0,2]}: 1>)
                {".", [2,0]} -> (<{".", [3,0]}: 1>, <{".", [1,0]}: 1>)
                {".", [0,2]} -> (<{".", [0,1]}: 1>)
                {".", [3,0]} -> (<{".", [3,1]}: 1>, <{".", [2,0]}: 1>)
                {".", [3,1]} -> (<{".", [3,0]}: 1>, <{".", [3,2]}: 1>)
                {".", [2,2]} -> (<{".", [3,2]}: 1>)
                {".", [3,2]} -> (<{".", [3,1]}: 1>, <{".", [2,2]}: 1>)
                """);
    }

    @Test
    void givenGrid_whenReduce_thenGraphIsReduced() {
        // Given
        String input = """
                ....
                .##.
                .#..
                """;
        Grid grid = Grid.of(input);
        char wall = '#';

        // When
        Graph<Point> graph = Graph.of(grid, wall).reduce();
        String result = graph.toString();

        // Then
        assertThat(result).hasToString("""
                {".", [0,0]} -> (<{".", [0,2]}: 2>, <{".", [3,0]}: 3>)
                {".", [0,2]} -> (<{".", [0,0]}: 2>)
                {".", [3,0]} -> (<{".", [0,0]}: 3>, <{".", [3,2]}: 2>)
                {".", [2,2]} -> (<{".", [3,2]}: 1>)
                {".", [3,2]} -> (<{".", [2,2]}: 1>, <{".", [3,0]}: 2>)
                """);
    }
}
