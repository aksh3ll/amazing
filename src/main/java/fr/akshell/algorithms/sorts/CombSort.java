package fr.akshell.algorithms.sorts;

import lombok.experimental.UtilityClass;

/**
 * Comb Sort
 * based on ://www.youtube.com/shorts/4Gml0elp1SY
 * and ://en.wikipedia.org/wiki/Comb_sort
 */
@UtilityClass
public class CombSort {

    public static <T extends Comparable<? super T>> void sort(T[] input) {
        int gap = input.length;
        float shrink = 1.3f;
        boolean sorted = false;

        while (!sorted) {
            gap = (int) Math.floor(gap / shrink);
            if (gap <= 1) {
                gap = 1;
                sorted = true;
            } else if (gap == 9 || gap == 10) {
                gap = 11;
            }

            int i = 0;
            while (i + gap < input.length) {
                if (input[i].compareTo(input[i + gap]) > 0) {
                    T temp = input[i];
                    input[i] = input[i + gap];
                    input[i + gap] = temp;
                    sorted = false;
                }
                i++;
            }
        }
    }
}
