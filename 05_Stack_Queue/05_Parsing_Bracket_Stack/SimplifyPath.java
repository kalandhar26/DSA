// Problem: Simplify Path (LeetCode 71)
// Link: https://leetcode.com/problems/simplify-path/
// Idea: Split on '/', use a stack for path components: '.' and '' skip,
// '..' pops, else push. Rebuild with leading '/'. O(n).

import java.util.*;

public class SimplifyPath {

    public static String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) {
                if (!stack.isEmpty()) stack.pollLast();
            } else {
                stack.addLast(part);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String p : stack) sb.append('/').append(p);
        return sb.length() == 0 ? "/" : sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(simplifyPath("/a/./b/../c/")); // /a/c
        System.out.println(simplifyPath("/home//foo/")); // /home/foo
        System.out.println(simplifyPath("/../"));        // /
        System.out.println(simplifyPath("/a/b/c/../../..")); // /
    }
}
