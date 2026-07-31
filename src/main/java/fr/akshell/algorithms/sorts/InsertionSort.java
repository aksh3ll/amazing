package fr.akshell.algorithms.sorts;

import lombok.experimental.UtilityClass;

/**
 * Insertion sort
 * ://en.wikipedia.org/wiki/Insertion_sort
 */
@UtilityClass
public class InsertionSort {

    public static <T extends Comparable<? super T>> void sort(T[] input) {
        int i = 1;
        while (i < input.length) {
            T x = input[i];
            int j = i;
            while (j > 0 && input[j - 1].compareTo(x) > 0) {
                input[j] = input[j - 1];
                j--;
            }
            input[j] = x;
            i++;
        }
    }
}
