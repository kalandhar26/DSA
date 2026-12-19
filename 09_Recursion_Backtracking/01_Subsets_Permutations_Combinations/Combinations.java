// Problem: Combinations (LeetCode 77)
// Link: https://leetcode.com/problems/combinations/
// Idea: Choose k elements from 1..n. DFS picks elements in increasing order
// (start index prevents duplicates/orderings). Prune when remaining < needed.
// O(C(n,k)).

import java.util.*;

public class Combinations {

    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(n, k, 1, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int n, int k, int start, List<Integer> path,
                                  List<List<Integer>> res) {
        if (path.size() == k) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i <= n; i++) {
            path.add(i);
            backtrack(n, k, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(combine(4, 2)); // [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    }
}
