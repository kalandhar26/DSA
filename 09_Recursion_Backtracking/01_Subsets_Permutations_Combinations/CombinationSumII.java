// Problem: Combination Sum II (LeetCode 40)
// Link: https://leetcode.com/problems/combination-sum-ii/
// Idea: Like Combination Sum but each number used AT MOST once and input may
// have duplicates. Sort; skip same-level duplicates (i>start && nums[i]==
// nums[i-1]); advance to i+1 after choosing. O(2^n).

import java.util.*;

public class CombinationSumII {

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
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
            if (cands[i] > target) break;
            if (i > start && cands[i] == cands[i - 1]) continue; // skip dup
            path.add(cands[i]);
            backtrack(cands, target - cands[i], i + 1, path, res); // each once
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(combinationSum2(new int[]{10,1,2,7,6,1,5}, 8));
        // [[1,1,6],[1,2,5],[1,7],[2,6]]
    }
}
