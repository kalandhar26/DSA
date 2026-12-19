// Problem: Find All Numbers Disappeared in an Array (LeetCode 448)
// Link: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
// Idea: Values are in [1,n]. Mark presence by negating nums[value-1];
// indices still positive are the missing numbers. O(n), O(1) extra.

import java.util.*;

public class FindAllNumbersDisappeared {

    public static List<Integer> findDisappearedNumbers(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] > 0) nums[idx] = -nums[idx];
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) res.add(i + 1);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findDisappearedNumbers(new int[]{4, 3, 2, 7, 8, 2, 3, 1}));
        // [5, 6]
    }
}
