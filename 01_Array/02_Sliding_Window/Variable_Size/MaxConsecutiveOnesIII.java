// Problem: Max Consecutive Ones III (LeetCode 1004)
// Link: https://leetcode.com/problems/max-consecutive-ones-iii/
// Idea: Can flip at most k zeros. Slide right counting zeros; while zeros > k,
// shrink left. Track the longest valid window. O(n).

public class MaxConsecutiveOnesIII {

    public static int longestOnes(int[] nums, int k) {
        int left = 0, zeros = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;
            while (zeros > k) {
                if (nums[left] == 0) zeros--;
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(longestOnes(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2)); // 6
    }
}
