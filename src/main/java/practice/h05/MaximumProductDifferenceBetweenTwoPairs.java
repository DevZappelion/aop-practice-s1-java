package practice.h05;

import java.util.Arrays;

//https://leetcode.com/problems/maximum-product-difference-between-two-pairs/
public class MaximumProductDifferenceBetweenTwoPairs {
    public int maxProductDifference(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        return nums[n - 1] * nums[n - 2]
                - nums[0] * nums[1];
    }
}