package fr.akshell.algorithms.sorts;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * ://en.wikipedia.org/wiki/Bubble_sort
 */
@ExtendWith(MockitoExtension.class)
class BubbleSortTest {

    @Test
    void givenUnsortedArray_whenSort_thenArrayIsSorted() {
        // Given
        Integer[] unsortedArray = {5, 3, 8, 4, 2};

        // When
        BubbleSort.sort(unsortedArray);

        // Then
        assertThat(unsortedArray).containsExactly(2, 3, 4, 5, 8);
    }
}