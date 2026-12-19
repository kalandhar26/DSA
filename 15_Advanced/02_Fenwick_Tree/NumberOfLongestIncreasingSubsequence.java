// Problem: Number of Longest Increasing Subsequence (LeetCode 673)
// Link: https://leetcode.com/problems/number-of-longest-increasing-subsequence/
// Idea: Process numbers in increasing order (batched for ties). For each x,
// query Fenwick over values < x for best (len, count) pair; x extends it.
// Fenwick nodes store the best pair in their range. Answer = sum of counts
// for elements achieving global max length. O(n log n).

import java.util.*;

public class NumberOfLongestIncreasingSubsequence {

    // Fenwick where each node holds the best (len,count) over its range
    static class Fenwick {
        int[] lens, cnts;
        Fenwick(int n) { lens = new int[n + 2]; cnts = new int[n + 2]; }

        // returns int[]{bestLen, countAtBestLen} over indices [1..i]
        int[] query(int i) {
            int bestLen = 0, bestCnt = 0;
            for (; i > 0; i -= i & -i) {
                if (lens[i] > bestLen) {
                    bestLen = lens[i];
                    bestCnt = cnts[i];
                } else if (lens[i] == bestLen) {
                    bestCnt += cnts[i];
                }
            }
            return new int[]{bestLen, bestCnt};
        }

        void update(int i, int newLen, int newCnt) {
            for (; i < lens.length; i += i & -i) {
                if (lens[i] < newLen) {
                    lens[i] = newLen;
                    cnts[i] = newCnt;
                } else if (lens[i] == newLen) {
                    cnts[i] += newCnt;
                }
            }
        }
    }

    public static int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        // rank[i] = position of nums[i] in sorted (1-based); duplicates share rank
        Map<Integer, Integer> rankMap = new HashMap<>();
        int r = 0;
        for (int v : sorted) if (!rankMap.containsKey(v)) rankMap.put(v, ++r);
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) rank[i] = rankMap.get(nums[i]);

        // process left-to-right (index order matters for LIS); query values
        // strictly smaller via rank-1, so equal values never pair up
        Fenwick bit = new Fenwick(r + 1);
        int[] elemLen = new int[n];
        int[] elemCnt = new int[n];
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int[] best = bit.query(rank[i] - 1);
            int newLen = best[0] + 1;
            int newCnt = best[1] == 0 ? 1 : best[1];
            bit.update(rank[i], newLen, newCnt);
            elemLen[i] = newLen;
            elemCnt[i] = newCnt;
            maxLen = Math.max(maxLen, newLen);
        }

        int ans = 0;
        for (int i = 0; i < n; i++)
            if (elemLen[i] == maxLen) ans += elemCnt[i];
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(findNumberOfLIS(new int[]{1,3,5,4,7})); // 2
        System.out.println(findNumberOfLIS(new int[]{2,2,1,2,3})); // 4
        System.out.println(findNumberOfLIS(new int[]{1,2,3,4,5})); // 1
    }
}
