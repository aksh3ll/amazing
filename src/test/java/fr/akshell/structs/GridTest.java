package fr.akshell.structs;

import java.util.Iterator;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ExtendWith(MockitoExtension.class)
class GridTest {

    @Test
    void givenInvalidLines_whenConstructor_thenExceptionIsThrown() {
        String[] invalidLines = new String[]{};

        assertThatThrownBy(() -> Grid.of(invalidLines))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input lines cannot be null or empty");

        assertThatThrownBy(() -> Grid.of((String[]) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input lines cannot be null or empty");
    }

    @Test
    void givenLines_whenOf_thenGridIsCreated() {
        // Given
        String[] lines = { "abc", "def", "ghi" };

        // When
        Grid grid = Grid.of(lines);

        // Then
        assertThat(grid)
                .isNotNull()
                .extracting(Grid::width, Grid::height, Grid::grid)
                .containsExactly(3, 3, new char[][]{
                        {'a', 'b', 'c'},
                        {'d', 'e', 'f'},
                        {'g', 'h', 'i'}
                });
    }

    @Test
    void givenGrid_whenStream_thenAllCoordinatesAreStreamed() {
        // Given
        String[] lines = { "abc", "def" };
        Grid grid = Grid.of(lines);

        // When
        var coordinates = grid.stream().toList();

        // Then
        assertThat(coordinates)
                .containsExactly(
                        Point.of("a", 0, 0), Point.of("b", 1, 0), Point.of("c",2, 0),
                        Point.of("d",0, 1), Point.of("e",1, 1), Point.of("f",2, 1)
                );
    }

    @Test
    void givenGrid_whenIterate_thenEndIsReached() {
        // Given
        Iterator<Point> iterator = Grid.of(".").iterator();
        iterator.next();

        // When & Then
        assertThat(iterator.hasNext()).isFalse();
    }

    @Test
    void givenGrid_whenIterateTooFar_thenNoSuchElementException() {
        // Given
        Iterator<Point> iterator = Grid.of(".").iterator();
        iterator.next();

        // When
        assertThatThrownBy(iterator::next).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void givenGrid_whenToString_thenStringRepresentationIsCorrect() {
        // Given
        String[] lines = { "abc", "def" };
        Grid grid = Grid.of(lines);

        // When
        String stringRepresentation = grid.toString();

        // Then
        assertThat(stringRepresentation).isEqualTo("abc\ndef\n");
    }

    @ParameterizedTest
    @CsvSource({"'abc\ndef\n','abc\ndef\n',true", "'abc\ndef\n','abc\nfed\n',false"})
    void givenGrid_whenEquals_thenEqualityIsTested(String inputA, String inputB, boolean expected) {
        // Given
        Grid gridA = Grid.of(inputA);
        Grid gridB = Grid.of(inputB);

        // When
        boolean result = gridA.equals(gridB);

        // Then
        assertThat(result).isEqualTo(expected);
    }

    @SuppressWarnings("EqualsWithItself")
    @Test
    void givenOneGrid_whenEquals_thenEqualityIsTested() {
        // Given
        Grid gridA = Grid.of("abc\ndef\n");
        Grid gridB = Grid.of("ab\nde\n");
        Grid gridC = Grid.of("abc\n");
        Object notAGrid = new Object();

        // When & Then
        assertThat(gridA.equals(gridA)).isTrue();
        assertThat(gridA.equals(gridB)).isFalse();
        assertThat(gridA.equals(gridC)).isFalse();
        assertThat(gridA.equals(notAGrid)).isFalse();
    }

    @Test
    void givenGrid_whenHashCode_thenValueIsReturned() {
        // Given
        Grid grid = Grid.of("abc\ndef\n");

        // When
        int result = grid.hashCode();

        // Then
        assertThat(result).isEqualTo(5054435);
    }

    @Test
    void givenGrid_whenIsValidCoordinateIsTrue_thenTrue() {
        Grid grid = Grid.of("abc\ndef\n");
        assertThat(grid.isValidCoordinate(0, 0)).isTrue();
    }

    @Test
    void givenGrid_whenIsValidCoordinateIsFalse_thenFalse() {
        Grid grid = Grid.of("abc\ndef\n");
        assertThat(grid.isValidCoordinate(-1, 0)).isFalse();
        assertThat(grid.isValidCoordinate(0, -1)).isFalse();
        assertThat(grid.isValidCoordinate(0, 3)).isFalse();
        assertThat(grid.isValidCoordinate(3, 0)).isFalse();
    }
}
