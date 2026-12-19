// Problem: Subsets II (LeetCode 90)
// Link: https://leetcode.com/problems/subsets-ii/
// Idea: Same as Subsets but input may have DUPLICATES. Sort first; at each
// level skip elements equal to the previous one AT THE SAME recursion level
// (use `i > start` check) to avoid duplicate subsets. O(2^n).

import java.util.*;

public class SubsetsII {

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int[] nums, int start, List<Integer> path,
                                  List<List<Integer>> res) {
        res.add(new ArrayList<>(path));
        for (int i = start; i < nums.length; i++) {
            if (i > start && nums[i] == nums[i - 1]) continue; // skip dup at same level
            path.add(nums[i]);
            backtrack(nums, i + 1, path, res);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(subsetsWithDup(new int[]{1, 2, 2}));
        // [[], [1], [1, 2], [1, 2, 2], [2], [2, 2]]
    }
}
