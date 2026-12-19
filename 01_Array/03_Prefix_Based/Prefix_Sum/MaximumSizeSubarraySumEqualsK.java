// Problem: Maximum Size Subarray Sum Equals K (LintCode)
// Link: https://www.lintcode.com/problem/maximum-size-subarray-sum-equals-k/description
// Idea: Same prefix-sum map trick as Subarray Sum Equals K, but instead of
// counting we keep the LONGEST subarray for each prefix sum seen.
// Store earliest index per prefix; answer = max(i - firstIndex(prefix-k)).
// O(n).

import java.util.*;

public class MaximumSizeSubarraySumEqualsK {

    public static int maxSubarrayLength(int[] nums, int k) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);
        int prefix = 0, best = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i];
            if (firstSeen.containsKey(prefix - k)) {
                best = Math.max(best, i - firstSeen.get(prefix - k));
            }
            firstSeen.putIfAbsent(prefix, i); // keep EARLIEST index
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubarrayLength(new int[]{1, -1, 5, -2, 3}, 3)); // 4
    }
}
