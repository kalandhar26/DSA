// Problem: Range Sum Query - Mutable (LeetCode 307)
// Link: https://leetcode.com/problems/range-sum-query-mutable/
// Idea: Segment tree over the array; update = point update O(log n),
// sumRange = range query O(log n). Iterative bottom-up segment tree (size
// padded to power of 2) is compact and fast.

public class RangeSumQueryMutable {

    static class NumArray {
        private int[] tree;
        private int n;

        public NumArray(int[] nums) {
            n = nums.length;
            tree = new int[2 * n];
            System.arraycopy(nums, 0, tree, n, n);
            for (int i = n - 1; i > 0; i--) tree[i] = tree[2 * i] + tree[2 * i + 1];
        }

        public void update(int index, int val) {
            int i = index + n;
            tree[i] = val;
            for (i /= 2; i >= 1; i /= 2) tree[i] = tree[2 * i] + tree[2 * i + 1];
        }

        public int sumRange(int left, int right) {
            int sum = 0;
            for (left += n, right += n + 1; left < right; left /= 2, right /= 2) {
                if ((left & 1) == 1) sum += tree[left++];
                if ((right & 1) == 1) sum += tree[--right];
            }
            return sum;
        }
    }

    public static void main(String[] args) {
        NumArray na = new NumArray(new int[]{1, 3, 5, 7, 9, 11});
        System.out.println(na.sumRange(0, 2));  // 9
        na.update(1, 2);
        System.out.println(na.sumRange(0, 2));  // 8
        System.out.println(na.sumRange(1, 3));  // 14
    }
}
