package org.modmed;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SortingExampleTest {

    private static final List<Integer> UNSORTED   = Arrays.asList(64, 34, 25, 12, 22, 11, 90);
    private static final List<Integer> SORTED     = Arrays.asList(11, 12, 22, 25, 34, 64, 90);
    private static final List<Integer> DUPLICATES = Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5);
    private static final List<Integer> DUP_SORTED = Arrays.asList(1, 1, 2, 3, 4, 5, 5, 6, 9);
    private static final List<Integer> NEGATIVES  = Arrays.asList(-5, 3, -1, 0, 7, -3);
    private static final List<Integer> NEG_SORTED = Arrays.asList(-5, -3, -1, 0, 3, 7);

    // --- Bubble Sort ---------------------------------------------------------

    @Test void bubbleSort_basic()      { assertEquals(SORTED,     SortingExample.bubbleSort(UNSORTED)); }
    @Test void bubbleSort_empty()      { assertEquals(List.of(),  SortingExample.bubbleSort(List.of())); }
    @Test void bubbleSort_single()     { assertEquals(List.of(1), SortingExample.bubbleSort(List.of(1))); }
    @Test void bubbleSort_duplicates() { assertEquals(DUP_SORTED, SortingExample.bubbleSort(DUPLICATES)); }
    @Test void bubbleSort_negatives()  { assertEquals(NEG_SORTED, SortingExample.bubbleSort(NEGATIVES)); }
    @Test void bubbleSort_doesNotMutateInput() {
        List<Integer> original = Arrays.asList(3, 1, 2);
        SortingExample.bubbleSort(original);
        assertEquals(Arrays.asList(3, 1, 2), original); // input unchanged
    }

    // --- Merge Sort ----------------------------------------------------------

    @Test void mergeSort_basic()      { assertEquals(SORTED,     SortingExample.mergeSort(UNSORTED)); }
    @Test void mergeSort_empty()      { assertEquals(List.of(),  SortingExample.mergeSort(List.of())); }
    @Test void mergeSort_single()     { assertEquals(List.of(1), SortingExample.mergeSort(List.of(1))); }
    @Test void mergeSort_duplicates() { assertEquals(DUP_SORTED, SortingExample.mergeSort(DUPLICATES)); }
    @Test void mergeSort_negatives()  { assertEquals(NEG_SORTED, SortingExample.mergeSort(NEGATIVES)); }

    // --- Built-in Sort -------------------------------------------------------

    @Test void builtInSort_basic()      { assertEquals(SORTED,     SortingExample.builtInSort(UNSORTED)); }
    @Test void builtInSort_duplicates() { assertEquals(DUP_SORTED, SortingExample.builtInSort(DUPLICATES)); }
    @Test void builtInSort_negatives()  { assertEquals(NEG_SORTED, SortingExample.builtInSort(NEGATIVES)); }

    // --- All three produce identical output ----------------------------------

    @Test void allAlgorithmsAgree() {
        List<Integer> bubble   = SortingExample.bubbleSort(UNSORTED);
        List<Integer> merge    = SortingExample.mergeSort(UNSORTED);
        List<Integer> builtin  = SortingExample.builtInSort(UNSORTED);
        assertEquals(bubble, merge);
        assertEquals(merge,  builtin);
    }
}