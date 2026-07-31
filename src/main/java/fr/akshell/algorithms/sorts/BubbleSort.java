package fr.akshell.algorithms.sorts;

import lombok.experimental.UtilityClass;

@UtilityClass
public class BubbleSort {

    public static <T extends Comparable<? super T>> void sort(T[] input) {
        int n = input.length;
        boolean swapped;
        do {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (input[i - 1].compareTo(input[i]) > 0) {
                    T temp = input[i];
                    input[i] = input[i - 1];
                    input[i - 1] = temp;
                    swapped = true;
                }
            }
        } while (swapped);
    }
}
