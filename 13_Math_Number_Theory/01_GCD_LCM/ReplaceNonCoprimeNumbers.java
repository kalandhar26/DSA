// Problem: Replace Non-Coprime Numbers in Array (LC 2197)
// Link: https://leetcode.com/problems/replace-non-coprime-numbers-in-array/
// Idea: Stack-based — when top of stack and new element share gcd>1, replace
// top with lcm(top,new) and recheck with new top. O(n log(max)).

import java.util.*;

public class ReplaceNonCoprimeNumbers {

    public static List<Long> replaceNonCoprimes(int[] nums) {
        Deque<Long> stack = new ArrayDeque<>();
        for (int num : nums) {
            long cur = num;
            while (!stack.isEmpty() && gcd(stack.peek(), cur) > 1) {
                long top = stack.pop();
                cur = lcm(top, cur);
            }
            stack.push(cur);
        }
        List<Long> res = new ArrayList<>(stack);
        Collections.reverse(res);
        return res;
    }

    private static long gcd(long a, long b) {
        while (b != 0) { long t = a % b; a = b; b = t; }
        return a;
    }

    private static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    public static void main(String[] args) {
        System.out.println(replaceNonCoprimes(new int[]{6,4,3,2,7,6,2}));
        // [6,4,3,2,7,6,2] -> pairs gcd>1 merged -> [12,4,3,14,6,2]? verify
        System.out.println(replaceNonCoprimes(new int[]{2,2,1,1}));
        // [4,1,1]
    }
}
