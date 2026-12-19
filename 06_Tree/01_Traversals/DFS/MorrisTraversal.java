// Problem: Morris Traversal — inorder without recursion or stack (GFG)
// Link: https://www.geeksforgeeks.org/problems/inorder-traversal/1
// Idea: Threaded tree — temporarily link a node's right subtree's leftmost
// node back to the node, letting us return without a stack. O(n) time,
// O(1) space.

public class MorrisTraversal {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    public static void morrisInorder(TreeNode root) {
        TreeNode cur = root;
        while (cur != null) {
            if (cur.left == null) {
                System.out.print(cur.val + " ");
                cur = cur.right;
            } else {
                // find rightmost node of left subtree
                TreeNode prev = cur.left;
                while (prev.right != null && prev.right != cur) {
                    prev = prev.right;
                }
                if (prev.right == null) {
                    prev.right = cur; // create thread
                    cur = cur.left;
                } else {
                    prev.right = null; // remove thread
                    System.out.print(cur.val + " ");
                    cur = cur.right;
                }
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        morrisInorder(root); // 4 2 5 1 3
    }
}
