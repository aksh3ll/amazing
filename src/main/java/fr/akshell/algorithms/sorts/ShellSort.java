package fr.akshell.algorithms.sorts;

import lombok.experimental.UtilityClass;

/**
 * Shell sort
 * ://en.wikipedia.org/wiki/Shellsort
 */
@UtilityClass
public class ShellSort {
    private static final int[] GAPS = {701, 301, 132, 57, 23, 10, 4, 1};

    public static <T extends Comparable<? super T>> void sort(T[] input) {
        for (int gap : GAPS) {
            for (int i = gap; i < input.length; i++) {
                T temp = input[i];
                int j;
                for (j = i; j >= gap && input[j - gap].compareTo(temp) > 0; j -= gap) {
                    input[j] = input[j - gap];
                }
                input[j] = temp;
            }
        }
    }
}
