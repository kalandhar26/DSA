// Problem: Climbing Stairs (LeetCode 70)
// Link: https://leetcode.com/problems/climbing-stairs/
// Idea: ways(n) = ways(n-1) + ways(n-2) — same recurrence as Fibonacci.
// Space-optimized to two variables. O(n).

public class ClimbingStairs {

    public static int climbStairs(int n) {
        if (n <= 2) return n;
        int prev2 = 1, prev1 = 2;
        for (int i = 3; i <= n; i++) {
            int cur = prev1 + prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(2));  // 2
        System.out.println(climbStairs(3));  // 3
        System.out.println(climbStairs(5));  // 8
    }
}
