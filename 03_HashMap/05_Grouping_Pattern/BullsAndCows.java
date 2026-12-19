// Problem: Bulls and Cows (LeetCode 299)
// Link: https://leetcode.com/problems/bulls-and-cows/
// Idea: Bulls = correct digit correct position; cows = correct digit wrong
// position. Count digit frequencies of secret and guess; cows = sum of
// min(freq) over digits, bulls counted separately. O(n).

import java.util.*;

public class BullsAndCows {

    public static String getHint(String secret, String guess) {
        int bulls = 0;
        int[] sCount = new int[10], gCount = new int[10];
        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i), g = guess.charAt(i);
            if (s == g) {
                bulls++;
            } else {
                sCount[s - '0']++;
                gCount[g - '0']++;
            }
        }
        int cows = 0;
        for (int d = 0; d < 10; d++) cows += Math.min(sCount[d], gCount[d]);
        return bulls + "A" + cows + "B";
    }

    public static void main(String[] args) {
        System.out.println(getHint("1807", "7810")); // 1A3B
        System.out.println(getHint("1123", "0111")); // 1A1B
    }
}
