// Problem: Find K-th Smallest Pair Distance (LeetCode 719)
// Link: https://leetcode.com/problems/find-k-th-smallest-pair-distance/
// Idea: Binary search on the distance D. Count pairs with |a-b| <= D in
// sorted array via two pointers — O(n) per check. Find smallest D where
// count >= k. O(n log range).

import java.util.Arrays;

public class FindKthSmallestPairDistance {

    public static int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int lo = 0, hi = nums[nums.length - 1] - nums[0];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countPairs(nums, mid) >= k) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    static int countPairs(int[] nums, int d) {
        int count = 0, left = 0;
        for (int right = 0; right < nums.length; right++) {
            while (nums[right] - nums[left] > d) left++;
            count += right - left;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(smallestDistancePair(new int[]{1, 3, 1}, 1)); // 0
        System.out.println(smallestDistancePair(new int[]{1, 6, 1, 14, 4, 1, 7, 9, 4, 10}, 7)); // 4
    }
}
