// Problem: Longest Path With Different Adjacent Characters (DP-on-trees version)
// Link: https://leetcode.com/problems/longest-path-with-different-adjacent-characters/
// Idea: Every path has unique topmost node; path = top + one downward branch.
// down[u] = 1 + max(down[v] where s[v]!=s[u]). O(n).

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

    private int dfs(int u) {
        int res = 1;
        for (int v : children.get(u)) {
            if (s.charAt(v) != s.charAt(u)) {
                res = Math.max(res, 1 + dfs(v));
            }
        }
        best = Math.max(best, res);
        return res;
    }

    public static void main(String[] args) {
        LongestPathWithDifferentAdjacentCharacters l =
            new LongestPathWithDifferentAdjacentCharacters();
        int[] parent = {-1,0,1,1,2,2};
        System.out.println(l.longestPath(parent, "abaccc")); // verify
    }
}
