// Problem: Candy (LeetCode 135)
// Link: https://leetcode.com/problems/candy/
// Idea: Two passes. Left pass: candy[i] >= candy[i-1]+1 if rating higher.
// Right pass: candy[i] >= candy[i+1]+1. Answer = sum. O(n).

import java.util.*;

public class Candy {

    public static int candy(int[] ratings) {
        int n = ratings.length;
        int[] candy = new int[n];
        Arrays.fill(candy, 1);
        // left to right: higher rating than left neighbor gets more
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) candy[i] = candy[i - 1] + 1;
        }
        // right to left
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) candy[i] = Math.max(candy[i], candy[i + 1] + 1);
        }
        int sum = 0;
        for (int c : candy) sum += c;
        return sum;
    }

    public static void main(String[] args) {
        System.out.println(candy(new int[]{1,0,2}));    // 5
        System.out.println(candy(new int[]{1,2,2}));    // 4
    }
}
