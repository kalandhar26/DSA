// Problem: Construct BST From Preorder (LeetCode 1008)
// Link: https://leetcode.com/problems/construct-binary-search-tree-from-preorder-traversal/
// Idea: Preorder of BST: first element is root; all following elements less
// than root belong to left subtree (contiguous), rest to right. Recursive
// helper builds with an index pointer and upper bound. O(n).

public class ConstructBSTFromPreorder {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int idx;
    private int[] pre;

    public TreeNode bstFromPreorder(int[] preorder) {
        pre = preorder;
        idx = 0;
        return build(Integer.MAX_VALUE);
    }

    // maxAllowed = upper bound for this subtree's values
    private TreeNode build(int maxAllowed) {
        if (idx >= pre.length || pre[idx] > maxAllowed) return null;
        int val = pre[idx++];
        TreeNode node = new TreeNode(val);
        node.left = build(val);          // left values < val
        node.right = build(maxAllowed);  // right values < ancestor bound
        return node;
    }

    static void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.val + " ");
        inorder(n.right);
    }

    public static void main(String[] args) {
        ConstructBSTFromPreorder c = new ConstructBSTFromPreorder();
        TreeNode root = c.bstFromPreorder(new int[]{8,5,1,7,10,12});
        inorder(root); // 1 5 7 8 10 12
        System.out.println();
    }
}
