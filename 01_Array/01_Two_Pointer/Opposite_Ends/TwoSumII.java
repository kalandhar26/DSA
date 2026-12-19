// Problem: Two Sum II - Input Array Is Sorted (LeetCode 167)
// Link: https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/
// Idea: Array is sorted, so start pointers at both ends. If the sum is too
// small move left forward; too big move right backward. O(n) time, O(1) space.
// (Same technique as TwoSumSorted.java in this folder.)

public class TwoSumII {

    public static int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) return new int[]{left + 1, right + 1}; // 1-indexed
            if (sum < target) left++;
            else right--;
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] res = twoSum(new int[]{2, 7, 11, 15}, 9);
        System.out.println(res[0] + ", " + res[1]); // 1, 2
    }
}
