package org.example;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StreamStatisticsTest {
    private StreamStatistics statistics;

    @BeforeEach
    void setUp() {
        statistics = new StreamStatistics();
    }

    @Test
    void calculatesStatisticsForMixedValues() {
        int[] nums = {4, -2, 7, 3, 3, 0};

        assertEquals(-2, statistics.minimumUsingStream(nums));
        assertEquals(7, statistics.maximumUsingStream(nums));
        assertEquals(15, statistics.sumUsingStream(nums));
        assertEquals(2, statistics.averageUsingStream(nums));
    }

    @Test
    void findsExtremaInArraysWithOneSign() {
        assertEquals(2, statistics.minimumUsingStream(new int[] {6, 2, 4}));
        assertEquals(-2, statistics.maximumUsingStream(new int[] {-6, -2, -4}));
    }

    @Test
    void handlesSingleValue() {
        int[] nums = {0};

        assertEquals(0, statistics.minimumUsingStream(nums));
        assertEquals(0, statistics.maximumUsingStream(nums));
        assertEquals(0, statistics.sumUsingStream(nums));
        assertEquals(0, statistics.averageUsingStream(nums));
    }

    @Test
    void truncatesNegativeAverageTowardZero() {
        assertEquals(-2, statistics.averageUsingStream(new int[] {-2, -3}));
    }

    @Test
    void averagesValuesWhoseSumExceedsIntRange() {
        int[] nums = {Integer.MAX_VALUE, Integer.MAX_VALUE};

        assertEquals(-2, statistics.sumUsingStream(nums));
        assertEquals(Integer.MAX_VALUE, statistics.averageUsingStream(nums));
    }

    @Test
    void averagesValuesWhoseSumFallsBelowIntRange() {
        int[] nums = {Integer.MIN_VALUE, Integer.MIN_VALUE};

        assertEquals(0, statistics.sumUsingStream(nums));
        assertEquals(Integer.MIN_VALUE, statistics.averageUsingStream(nums));
    }

    @Test
    void handlesEmptyArray() {
        int[] nums = {};

        assertEquals(0, statistics.sumUsingStream(nums));
        assertThrows(NoSuchElementException.class, () -> statistics.minimumUsingStream(nums));
        assertThrows(NoSuchElementException.class, () -> statistics.maximumUsingStream(nums));
        assertThrows(NoSuchElementException.class, () -> statistics.averageUsingStream(nums));
    }
}
