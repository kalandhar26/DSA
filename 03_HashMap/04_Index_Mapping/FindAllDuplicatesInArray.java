// Problem: Find All Duplicates in an Array (LeetCode 442)
// Link: https://leetcode.com/problems/find-all-duplicates-in-an-array/
// Idea: Values in [1,n]. Use the array itself as the visited-marker:
// negate nums[value-1] when seen; a negative entry means the value appeared
// twice. O(n), O(1) extra.

import java.util.*;

public class FindAllDuplicatesInArray {

    public static List<Integer> findDuplicates(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int idx = Math.abs(nums[i]) - 1;
            if (nums[idx] < 0) {
                res.add(Math.abs(nums[i]));
            } else {
                nums[idx] = -nums[idx];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicates(new int[]{4, 3, 2, 7, 8, 2, 3, 1})); // [2, 3]
        System.out.println(findDuplicates(new int[]{1, 2, 3}));               // []
    }
}
