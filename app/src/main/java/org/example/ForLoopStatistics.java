package org.example;

import java.util.NoSuchElementException;

public class ForLoopStatistics {
    public int maximumUsingForLoop(int[] nums) {
        isAtLestOne(nums);
        int maximum = nums[0];
        for (int num : nums) {
            maximum = Math.max(maximum, num);
        }
        return maximum;
    }

    public int minimumUsingForLoop(int[] nums) {
        isAtLestOne(nums);
        int minimum = nums[0];
        for (int num : nums) {
            minimum = Math.min(minimum, num);
        }
        return minimum;
    }

    public int sumUsingForLoop(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return sum;
    }

    public int averageUsingForLoop(int[] nums) {
        isAtLestOne(nums);
        long sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return (int) (sum / nums.length);
    }

    private void isAtLestOne(int[] nums) {
        if (nums.length == 0) {
            throw new NoSuchElementException("Array must contain at least one number.");
        }
    }
}
