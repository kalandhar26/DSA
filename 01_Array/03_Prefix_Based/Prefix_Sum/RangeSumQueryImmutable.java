// Problem: Range Sum Query - Immutable (LeetCode 303)
// Link: https://leetcode.com/problems/range-sum-query-immutable/
// Idea: Precompute prefix sums once; rangeSum(i,j) = prefix[j+1]-prefix[i].
// O(n) build, O(1) per query.

public class RangeSumQueryImmutable {

    static class NumArray {
        private final int[] prefix;

        NumArray(int[] nums) {
            prefix = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++)
                prefix[i + 1] = prefix[i] + nums[i];
        }

        int sumRange(int left, int right) {
            return prefix[right + 1] - prefix[left];
        }
    }

    public static void main(String[] args) {
        NumArray na = new NumArray(new int[]{-2, 0, 3, -5, 2, -1});
        System.out.println(na.sumRange(0, 2));  // 1
        System.out.println(na.sumRange(2, 5));  // -1
        System.out.println(na.sumRange(0, 5));  // -3
    }
}
