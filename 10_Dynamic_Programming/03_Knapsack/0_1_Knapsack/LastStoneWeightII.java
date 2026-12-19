// Problem: Last Stone Weight II (LeetCode 1049)
// Link: https://leetcode.com/problems/last-stone-weight-ii/
// Idea: Partition stones into two piles differing by min amount — same as
// Partition Equal Subset Sum: find subset sum closest to total/2.
// Answer = total - 2*bestSubsetSum. O(n*sum).

public class LastStoneWeightII {

    public static int lastStoneWeightII(int[] stones) {
        int total = 0;
        for (int s : stones) total += s;
        int half = total / 2;
        boolean[] dp = new boolean[half + 1];
        dp[0] = true;
        for (int s : stones) {
            for (int w = half; w >= s; w--) {
                dp[w] |= dp[w - s];
            }
        }
        int best = 0;
        for (int w = half; w >= 0; w--) {
            if (dp[w]) { best = w; break; }
        }
        return total - 2 * best;
    }

    public static void main(String[] args) {
        System.out.println(lastStoneWeightII(new int[]{2,7,4,1,8,1})); // 1
        System.out.println(lastStoneWeightII(new int[]{1,1}));        // 0
    }
}
