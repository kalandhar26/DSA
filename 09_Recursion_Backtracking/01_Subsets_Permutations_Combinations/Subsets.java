// Problem: Subsets (LeetCode 78)
// Link: https://leetcode.com/problems/subsets/
// Idea: Every element has 2 choices: include or exclude. DFS builds all 2^n
// subsets; add a snapshot at every node. O(2^n).

import java.util.*;

public class Subsets {

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int[] nums, int start, List<Integer> path,
                                  List<List<Integer>> res) {
        res.add(new ArrayList<>(path)); // every prefix is a valid subset
        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);
            backtrack(nums, i + 1, path, res);
            path.remove(path.size() - 1); // backtrack
        }
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[]{1, 2, 3}));
        // [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
    }
}
