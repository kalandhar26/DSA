// Problem: Remove K Digits (LeetCode 402)
// Link: https://leetcode.com/problems/remove-k-digits/
// Idea: Monotonic increasing stack — pop larger digits while we can still
// remove k digits, to keep the smallest possible number. Then strip leading
// zeros. O(n).

import java.util.*;

public class RemoveKDigits {

    public static String removeKdigits(String num, int k) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : num.toCharArray()) {
            while (k > 0 && !stack.isEmpty() && stack.peek() > c) {
                stack.pop();
                k--;
            }
            stack.push(c);
        }
        while (k > 0) {
            stack.pop();
            k--;
        }
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) sb.append(stack.pollLast());
        // strip leading zeros
        int i = 0;
        while (i < sb.length() - 1 && sb.charAt(i) == '0') i++;
        return sb.substring(i);
    }

    public static void main(String[] args) {
        System.out.println(removeKdigits("1432219", 3)); // "1219"
        System.out.println(removeKdigits("10200", 1));   // "200" -> "0200"->"200"
        System.out.println(removeKdigits("10", 2));      // "0"
    }
}
