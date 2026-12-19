// Problem: Set Mismatch (LeetCode 645)
// Link: https://leetcode.com/problems/set-mismatch/
// Idea: nums = [1..n] with one duplicated (dup) and one missing (missing).
// Sum trick: sum(nums) - n(n+1)/2 = dup - missing. Sum of squares gives
// dup^2 - missing^2. Solve the two equations. O(n), O(1).

public class SetMismatch {

    public static int[] findErrorNums(int[] nums) {
        int n = nums.length;
        long sum = 0, sqSum = 0;
        for (int x : nums) {
            sum += x;
            sqSum += (long) x * x;
        }
        long expectedSum = (long) n * (n + 1) / 2;
        long expectedSq = (long) n * (n + 1) * (2L * n + 1) / 6;
        long diff = sum - expectedSum;          // dup - missing
        long sqDiff = sqSum - expectedSq;       // dup^2 - missing^2
        long sum2 = sqDiff / diff;              // dup + missing
        int dup = (int) ((diff + sum2) / 2);
        int missing = (int) (sum2 - dup);
        return new int[]{dup, missing};
    }

    public static void main(String[] args) {
        int[] res = findErrorNums(new int[]{1, 2, 2, 4});
        System.out.println(res[0] + ", " + res[1]); // 2, 3
    }
}
