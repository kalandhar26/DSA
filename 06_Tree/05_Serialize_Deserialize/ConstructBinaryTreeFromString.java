// Problem: Construct Binary Tree From String (LeetCode-style, e.g. "4(2(3)(1))(6(5)(7))")
// Link: https://leetcode.com/discuss/general-discussion/127889/ser-des-bst-bst-lc449-serialize-deserialize-bst-lc297-serialize-deserialize-binary-tree
// Idea: Recursive descent parser: read int, if '(' parse left subtree,
// if ',' parse right subtree, expect ')'. O(n).

public class ConstructBinaryTreeFromString {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int v) { val = v; }
    }

    private int idx;
    private String str;

    public TreeNode str2tree(String s) {
        str = s;
        idx = 0;
        return parse();
    }

    private TreeNode parse() {
        // read number (handle negative)
        int sign = 1;
        if (str.charAt(idx) == '-') {
            sign = -1;
            idx++;
        }
        int num = 0;
        while (idx < str.length() && Character.isDigit(str.charAt(idx))) {
            num = num * 10 + (str.charAt(idx) - '0');
            idx++;
        }
        TreeNode node = new TreeNode(sign * num);
        if (idx < str.length() && str.charAt(idx) == '(') {
            idx++; // consume '('
            node.left = parse();
            if (str.charAt(idx) == ',') {
                idx++;
                node.right = parse();
            }
            idx++; // consume ')'
        }
        return node;
    }

    static void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.val + " ");
        inorder(n.right);
    }

    public static void main(String[] args) {
        ConstructBinaryTreeFromString c = new ConstructBinaryTreeFromString();
        TreeNode root = c.str2tree("4(2(3)(1))(6(5)(7))");
        inorder(root); // 3 2 1 4 5 6 7
        System.out.println();
    }
}
