// Problem: 4Sum (LeetCode 18)
// Link: https://leetcode.com/problems/4sum/
// Idea: Sort, then two nested loops + two pointers for the inner pair.
// Skip duplicates at every level. O(n^3).

import java.util.*;

public class FourSum {

    public static List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                long sum2 = (long) nums[i] + nums[j];
                if (sum2 + nums[j + 1] + nums[j + 2] > target) break;
                if (sum2 + nums[n - 2] + nums[n - 1] < target) continue;
                int lo = j + 1, hi = n - 1;
                while (lo < hi) {
                    long sum = sum2 + nums[lo] + nums[hi];
                    if (sum == target) {
                        res.add(Arrays.asList(nums[i], nums[j], nums[lo], nums[hi]));
                        while (lo < hi && nums[lo] == nums[lo + 1]) lo++;
                        while (lo < hi && nums[hi] == nums[hi - 1]) hi--;
                        lo++; hi--;
                    } else if (sum < target) lo++;
                    else hi--;
                }
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(fourSum(new int[]{1,0,-1,0,-2,2}, 0));
        // [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
        System.out.println(fourSum(new int[]{2,2,2,2}, 8)); // [[2,2,2,2]]
    }
}
