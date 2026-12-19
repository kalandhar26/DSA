// Problem: Longest Path With Different Adjacent Characters (LeetCode 2246)
// Link: https://leetcode.com/problems/longest-path-with-different-adjacent-characters/
// Idea: Every path in a tree has a unique node closest to the root, and the
// rest of the path lies in ONE child's subtree. So compute down[u] = length
// (nodes) of the longest valid downward path starting at u:
//   down[u] = 1 + max{ down[v] : child v, s[v] != s[u] }
// Answer = max(down) - 1 edges. O(n).

import java.util.*;

public class LongestPathWithDifferentAdjacentCharacters {

    private List<List<Integer>> children;
    private String s;
    private int best;

    public int longestPath(int[] parent, String s) {
        this.s = s;
        int n = s.length();
        children = new ArrayList<>();
        for (int i = 0; i < n; i++) children.add(new ArrayList<>());
        for (int i = 1; i < n; i++) children.get(parent[i]).add(i);
        best = 1;
        dfs(0);
        return best - 1;
    }

    // returns length (nodes) of longest valid path starting at u going down
    private int dfs(int u) {
        int res = 1;
        for (int v : children.get(u)) {
            if (s.charAt(v) == s.charAt(u)) continue;
            res = Math.max(res, 1 + dfs(v));
        }
        best = Math.max(best, res);
        return res;
    }

    public static void main(String[] args) {
        LongestPathWithDifferentAdjacentCharacters l =
            new LongestPathWithDifferentAdjacentCharacters();
        int[] parent = {-1,0,1,1,2,2};
        String s = "abaccc";
        System.out.println(l.longestPath(parent, s)); // 4
    }
}
