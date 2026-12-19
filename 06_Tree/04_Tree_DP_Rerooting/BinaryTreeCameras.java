// Problem: Binary Tree Cameras (LeetCode 832)
// Link: https://leetcode.com/problems/binary-tree-cameras/
// Idea: Greedy DP on trees. Each node returns state: 0=covered by child
// camera, 1=has camera, 2=uncovered (needs parent to cover). Place camera at
// parent of uncovered nodes. O(n).

public class BinaryTreeCameras {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int cameras = 0;

    public int minCameraCover(TreeNode root) {
        dfs(root);
        return cameras;
    }

    // returns 0: node covered (by child cam), 1: node has camera, 2: node needs coverage
    private int dfs(TreeNode node) {
        if (node == null) return 0;
        int l = dfs(node.left);
        int r = dfs(node.right);
        if (l == 2 || r == 2) {
            cameras++;
            return 1;
        }
        if (l == 1 || r == 1) return 0;
        return 2;
    }

    public static void main(String[] args) {
        BinaryTreeCameras b = new BinaryTreeCameras();
        TreeNode root = new TreeNode(0);
        root.left = new TreeNode(0);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(0);
        root.right = new TreeNode(0);
        System.out.println(b.minCameraCover(root)); // 1
    }
}
