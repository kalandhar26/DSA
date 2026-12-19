// Problem: Path Sum III (LeetCode 437)
// Link: https://leetcode.com/problems/path-sum-iii/
// Idea: Count paths with sum target starting ANYWHERE (not just root).
// Prefix-sum on the current root-to-node path stored in a hashmap:
// paths ending at node = freq[prefixSum - target]. Recurse with backtracking.
// O(n).

import java.util.*;

public class PathSumIII {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private Map<Long, Integer> prefixCount;

    public int pathSum(TreeNode root, int targetSum) {
        prefixCount = new HashMap<>();
        prefixCount.put(0L, 1); // empty path prefix
        return dfs(root, 0, targetSum);
    }

    private int dfs(TreeNode node, long sum, int target) {
        if (node == null) return 0;
        sum += node.val;
        int count = prefixCount.getOrDefault(sum - target, 0);
        prefixCount.merge(sum, 1, Integer::sum);
        count += dfs(node.left, sum, target);
        count += dfs(node.right, sum, target);
        prefixCount.merge(sum, -1, Integer::sum); // backtrack
        return count;
    }

    public static void main(String[] args) {
        PathSumIII p = new PathSumIII();
        TreeNode root = new TreeNode(10);
        root.left = new TreeNode(5);
        root.right = new TreeNode(-3);
        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(2);
        root.left.right.right = new TreeNode(-1);
        root.right.right = new TreeNode(11);
        root.left.left.left = new TreeNode(3);
        root.left.left.right = new TreeNode(-2);
        System.out.println(p.pathSum(root, 8)); // 6
    }
}
