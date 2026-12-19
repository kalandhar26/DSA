// Problem: Combination Sum (LeetCode 39)
// Link: https://leetcode.com/problems/combination-sum/
// Idea: Candidates may repeat -> stay at same index (i, not i+1) after
// choosing. Prune when target < 0; since sorted, break early. O(result size).

import java.util.*;

public class CombinationSum {

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(candidates, target, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int[] cands, int target, int start,
                                  List<Integer> path, List<List<Integer>> res) {
        if (target == 0) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = start; i < cands.length; i++) {
            if (cands[i] > target) break; // sorted -> no point continuing
            path.add(cands[i]);
            backtrack(cands, target - cands[i], i, path, res); // i allows reuse
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(combinationSum(new int[]{2,3,6,7}, 7));
        // [[2,2,3],[7]]
    }
}
