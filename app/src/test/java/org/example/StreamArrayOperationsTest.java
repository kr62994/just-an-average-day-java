package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StreamArrayOperationsTest {
    private StreamArrayOperations operations;

    @BeforeEach
    void setUp() {
        operations = new StreamArrayOperations();
    }

    @Test
    void keepsEvenValuesInOrderIncludingZeroAndDuplicates() {
        int[] nums = {4, -3, -2, 0, 4, 1};

        assertArrayEquals(new int[] {4, -2, 0, 4}, operations.evensOnly(nums));
    }

    @Test
    void keepsOddValuesInOrderIncludingNegativeValuesAndDuplicates() {
        int[] nums = {3, -2, -5, 0, 3, 1};

        assertArrayEquals(new int[] {3, -5, 3, 1}, operations.oddsOnly(nums));
    }

    @Test
    void returnsEmptyArrayWhenThereAreNoEvenValues() {
        assertArrayEquals(new int[0], operations.evensOnly(new int[] {-3, 1, 5}));
    }

    @Test
    void returnsEmptyArrayWhenThereAreNoOddValues() {
        assertArrayEquals(new int[0], operations.oddsOnly(new int[] {-2, 0, 4}));
    }

    @Test
    void addsFiveToEachValueInANewArray() {
        int[] nums = {-7, 0, 5};

        int[] result = operations.addFive(nums);

        assertArrayEquals(new int[] {-2, 5, 10}, result);
        assertNotSame(nums, result);
        assertArrayEquals(new int[] {-7, 0, 5}, nums);
    }

    @Test
    void squaresEachValueInANewArray() {
        int[] nums = {-4, 0, 3};

        int[] result = operations.squareNumbers(nums);

        assertArrayEquals(new int[] {16, 0, 9}, result);
        assertNotSame(nums, result);
        assertArrayEquals(new int[] {-4, 0, 3}, nums);
    }

    @Test
    void handlesEmptyArrays() {
        int[] nums = {};

        assertArrayEquals(new int[0], operations.evensOnly(nums));
        assertArrayEquals(new int[0], operations.oddsOnly(nums));
        assertArrayEquals(new int[0], operations.addFive(nums));
        assertArrayEquals(new int[0], operations.squareNumbers(nums));
    }
}
