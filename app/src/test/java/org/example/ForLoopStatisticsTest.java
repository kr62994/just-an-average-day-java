package org.example;

import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ForLoopStatisticsTest {
    private ForLoopStatistics statistics;

    @BeforeEach
    void setUp() {
        statistics = new ForLoopStatistics();
    }

    @Test
    void calculatesStatisticsForMixedValues() {
        int[] nums = {4, -2, 7, 3, 3, 0};

        assertEquals(-2, statistics.minimumUsingForLoop(nums));
        assertEquals(7, statistics.maximumUsingForLoop(nums));
        assertEquals(15, statistics.sumUsingForLoop(nums));
        assertEquals(2, statistics.averageUsingForLoop(nums));
    }


    @Test
    void handlesSingleValue() {
        int[] nums = {0};

        assertEquals(0, statistics.minimumUsingForLoop(nums));
        assertEquals(0, statistics.maximumUsingForLoop(nums));
        assertEquals(0, statistics.sumUsingForLoop(nums));
        assertEquals(0, statistics.averageUsingForLoop(nums));
    }


    @Test
    void averagesValuesWhoseSumExceedsIntRange() {
        int[] nums = {Integer.MAX_VALUE, Integer.MAX_VALUE};

        assertEquals(-2, statistics.sumUsingForLoop(nums));
        assertEquals(Integer.MAX_VALUE, statistics.averageUsingForLoop(nums));
    }

    @Test
    void handlesEmptyArray() {
        int[] nums = {};

        assertEquals(0, statistics.sumUsingForLoop(nums));
        assertThrows(NoSuchElementException.class, () -> statistics.minimumUsingForLoop(nums));
        assertThrows(NoSuchElementException.class, () -> statistics.maximumUsingForLoop(nums));
        assertThrows(NoSuchElementException.class, () -> statistics.averageUsingForLoop(nums));
    }
}
