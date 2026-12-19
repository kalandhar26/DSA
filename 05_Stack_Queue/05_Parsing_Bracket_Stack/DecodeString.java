// Problem: Decode String (LeetCode 394)
// Link: https://leetcode.com/problems/decode-string/
// Idea: Recursive/stack decoding — 'k[' pushes repeat context, ']' pops and
// expands the inner string k times. Stack of (count, StringBuilder).
// O(result length).

import java.util.*;

public class DecodeString {

    public static String decodeString(String s) {
        Deque<int[]> countStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        StringBuilder cur = new StringBuilder();
        int k = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                countStack.push(new int[]{k});
                strStack.push(cur);
                cur = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                int count = countStack.pop()[0];
                StringBuilder prev = strStack.pop();
                String repeated = cur.toString().repeat(count);
                prev.append(repeated);
                cur = prev;
            } else {
                cur.append(c);
            }
        }
        return cur.toString();
    }

    public static void main(String[] args) {
        System.out.println(decodeString("3[a2[c]]"));     // aaaccc
        System.out.println(decodeString("2[ab3[cd]]"));   // abcdcababcdc? -> abcdcdabcdcd
        System.out.println(decodeString("10[a]"));        // aaaaaaaaaa
    }
}
