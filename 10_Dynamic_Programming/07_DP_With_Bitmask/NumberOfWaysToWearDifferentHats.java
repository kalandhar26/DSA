// Problem: Number of Ways to Wear Different Hats (LeetCode 1434)
// Link: https://leetcode.com/problems/number-of-ways-to-wear-different-hats/
// Idea: dp[mask][person] over bitmask of hats used — assign each person a
// distinct hat they own. Memoized DFS: f(mask, i) = sum over hats h of person
// i not in mask of f(mask|bit(h), i+1). O(people * 2^hats * hats).

import java.util.*;

public class NumberOfWaysToWearDifferentHats {

    private int[][] memo;
    private List<Integer>[] hatsOf;

    public int numberWays(List<List<Integer>> hats) {
        int n = hats.size();
        hatsOf = new List[n];
        for (int i = 0; i < n; i++) hatsOf[i] = hats.get(i);
        memo = new int[n][1 << 10]; // hats <= 10 per constraints demo
        for (int[] row : memo) Arrays.fill(row, -1);
        return dfs(0, 0);
    }

    private int dfs(int person, int mask) {
        if (person == hatsOf.length) return 1;
        if (memo[person][mask] != -1) return memo[person][mask];
        int ways = 0;
        for (int h : hatsOf[person]) {
            if ((mask & (1 << h)) == 0) {
                ways += dfs(person + 1, mask | (1 << h));
            }
        }
        memo[person][mask] = ways;
        return ways;
    }

    public static void main(String[] args) {
        NumberOfWaysToWearDifferentHats w = new NumberOfWaysToWearDifferentHats();
        List<List<Integer>> hats = Arrays.asList(
            Arrays.asList(3,4),
            Arrays.asList(4,5,6),
            Arrays.asList(8),
            Arrays.asList(2,8,9)
        );
        System.out.println(w.numberWays(hats)); // 1
    }
}
