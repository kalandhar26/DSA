// Problem: Maximum Length of Pair Chain (LeetCode 646)
// Link: https://leetcode.com/problems/maximum-length-of-pair-chain/
// Idea: Like activity selection — sort pairs by SECOND value; greedily take
// pair if its first >= last taken second. O(n log n).

import java.util.*;

public class MaximumLengthOfPairChain {

    public static int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[1])); // by second
        int chain = 0, lastSecond = Integer.MIN_VALUE;
        for (int[] p : pairs) {
            if (p[0] >= lastSecond) {
                chain++;
                lastSecond = p[1];
            }
        }
        return chain;
    }

    public static void main(String[] args) {
        int[][] pairs = {{1,2},{2,3},{3,4}};
        System.out.println(findLongestChain(pairs)); // 2
        int[][] p2 = {{5,6},{1,2},{4,7}};
        System.out.println(findLongestChain(p2)); // 2? [[1,2],[4,7]] or [[1,2],[5,6]] -> 2
    }
}
