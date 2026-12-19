// Problem: Largest Number (LeetCode 179)
// Link: https://leetcode.com/problems/largest-number/
// Idea: Sort numbers by comparing CONCATENATIONS: a before b if
// (a+b) > (b+a) lexicographically. Greedy pairwise ordering. O(n log n * len).

import java.util.*;

public class LargestNumber {

    public static String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) strs[i] = String.valueOf(nums[i]);
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));
        StringBuilder sb = new StringBuilder();
        for (String s : strs) sb.append(s);
        // handle all-zeros -> "0"
        String res = sb.toString();
        if (res.charAt(0) == '0') {
            int i = 0;
            while (i < res.length() && res.charAt(i) == '0') i++;
            return i == res.length() ? "0" : res.substring(i);
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(largestNumber(new int[]{10,2}));        // "210"
        System.out.println(largestNumber(new int[]{3,30,34,5,9})); // "9534330"
        System.out.println(largestNumber(new int[]{0,0}));          // "0"
    }
}
