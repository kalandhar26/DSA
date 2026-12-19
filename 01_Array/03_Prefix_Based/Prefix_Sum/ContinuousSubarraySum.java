// Problem: Continuous Subarray Sum (LeetCode 523)
// Link: https://leetcode.com/problems/continuous-subarray-sum/
// Idea: Subarray sum divisible by k <=> prefix[i] % k == prefix[j] % k.
// Store first index where each remainder occurs; if the gap is >= 2,
// we found a valid subarray of length >= 2. O(n).

import java.util.*;

public class ContinuousSubarraySum {

    public static boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1); // empty prefix at "index -1" allows length>=1
        int prefix = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix = (prefix + nums[i]) % k;
            if (firstSeen.containsKey(prefix)) {
                if (i - firstSeen.get(prefix) >= 2) return true;
            } else {
                firstSeen.put(prefix, i);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(checkSubarraySum(new int[]{23, 2, 4, 6, 7}, 6)); // true
        System.out.println(checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 6)); // false
    }
}
