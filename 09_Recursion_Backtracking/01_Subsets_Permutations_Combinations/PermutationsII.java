// Problem: Permutations II (LeetCode 47)
// Link: https://leetcode.com/problems/permutations-ii/
// Idea: Duplicates allowed in input — sort, then at each level skip an
// element if it's equal to the previous AND the previous is unused
// (nums[i]==nums[i-1] && !used[i-1] means same-level duplicate). O(n!).

import java.util.*;

public class PermutationsII {

    public static List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int[] nums, boolean[] used, List<Integer> path,
                                  List<List<Integer>> res) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(nums[i]);
            backtrack(nums, used, path, res);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(permuteUnique(new int[]{1, 1, 2})); // 3 unique perms
    }
}
