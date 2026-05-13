package org.modmed;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Demonstrates sorting a list of numbers in ascending order.
 *
 * Implementations covered:
 *   1. Bubble Sort   — O(n²) simple, educational
 *   2. Merge Sort    — O(n log n) efficient, stable
 *   3. Built-in sort — O(n log n) via Collections.sort / Arrays.sort
 */
public class SortingExample {

    // -------------------------------------------------------------------------
    // 1. Bubble Sort — O(n²) time, O(1) space
    //    Simple but slow for large inputs. Good for understanding the basics.
    // -------------------------------------------------------------------------

    /**
     * Sorts a list of integers in ascending order using Bubble Sort.
     *
     * Strategy: repeatedly walk the list and swap adjacent elements that are
     * out of order. Each full pass "bubbles" the largest unsorted value to its
     * correct position at the end.
     *
     * Time  complexity: O(n²) average and worst case
     * Space complexity: O(1) — sorts in place
     */
    public static List<Integer> bubbleSort(List<Integer> numbers) {
        List<Integer> list = new ArrayList<>(numbers); // work on a copy
        int n = list.size();

        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;

            // After each pass, the last (pass) elements are already in place
            for (int i = 0; i < n - 1 - pass; i++) {
                if (list.get(i) > list.get(i + 1)) {
                    // Swap out-of-order neighbours
                    int temp = list.get(i);
                    list.set(i, list.get(i + 1));
                    list.set(i + 1, temp);
                    swapped = true;
                }
            }

            // Early exit: if no swaps occurred the list is already sorted
            if (!swapped) break;
        }

        return list;
    }

    // -------------------------------------------------------------------------
    // 2. Merge Sort — O(n log n) time, O(n) space
    //    Efficient divide-and-conquer. Preferred for large or nearly-sorted data.
    // -------------------------------------------------------------------------

    /**
     * Sorts a list of integers in ascending order using Merge Sort.
     *
     * Strategy: recursively split the list in half until each piece has one
     * element, then merge the pieces back together in sorted order.
     *
     * Time  complexity: O(n log n) — guaranteed for all cases
     * Space complexity: O(n) — needs auxiliary lists during merging
     */
    public static List<Integer> mergeSort(List<Integer> numbers) {
        if (numbers.size() <= 1) {
            return new ArrayList<>(numbers); // base case: already sorted
        }

        int mid = numbers.size() / 2;

        // Divide
        List<Integer> left  = mergeSort(numbers.subList(0, mid));
        List<Integer> right = mergeSort(numbers.subList(mid, numbers.size()));

        // Conquer
        return merge(left, right);
    }

    /** Merges two sorted lists into one sorted list. */
    private static List<Integer> merge(List<Integer> left, List<Integer> right) {
        List<Integer> result = new ArrayList<>();
        int l = 0, r = 0;

        // Pick the smaller head element from each list until one list is exhausted
        while (l < left.size() && r < right.size()) {
            if (left.get(l) <= right.get(r)) {
                result.add(left.get(l++));
            } else {
                result.add(right.get(r++));
            }
        }

        // Append whatever remains in the non-exhausted list
        result.addAll(left.subList(l, left.size()));
        result.addAll(right.subList(r, right.size()));

        return result;
    }

    // -------------------------------------------------------------------------
    // 3. Built-in Sort — O(n log n) via Java's TimSort
    //    Preferred in production code: battle-tested, adaptive, stable.
    // -------------------------------------------------------------------------

    /**
     * Sorts a list of integers using Java's built-in Collections.sort.
     *
     * Internally uses TimSort — a hybrid of Merge Sort and Insertion Sort that
     * is optimised for real-world data (e.g. partially ordered sequences).
     *
     * Time  complexity: O(n log n) worst case, O(n) for already-sorted input
     * Space complexity: O(n)
     */
    public static List<Integer> builtInSort(List<Integer> numbers) {
        List<Integer> list = new ArrayList<>(numbers);
        Collections.sort(list); // or: list.sort(Comparator.naturalOrder())
        return list;
    }

    // -------------------------------------------------------------------------
    // Demo
    // -------------------------------------------------------------------------

    public static void main(String[] args) {
        List<Integer> input = Arrays.asList(64, 34, 25, 12, 22, 11, 90);
        System.out.println("Input:       " + input);

        System.out.println("Bubble Sort: " + bubbleSort(input));
        System.out.println("Merge Sort:  " + mergeSort(input));
        System.out.println("Built-in:    " + builtInSort(input));

        // Edge cases
        System.out.println("\n--- Edge Cases ---");
        System.out.println("Empty:       " + bubbleSort(List.of()));
        System.out.println("Single:      " + bubbleSort(List.of(42)));
        System.out.println("Duplicates:  " + mergeSort(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5)));
        System.out.println("Negatives:   " + builtInSort(Arrays.asList(-5, 3, -1, 0, 7, -3)));
    }
}
