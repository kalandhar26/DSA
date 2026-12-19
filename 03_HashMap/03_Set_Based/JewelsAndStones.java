// Problem: Jewels and Stones (LeetCode 771)
// Link: https://leetcode.com/problems/jewels-and-stones/
// Idea: Put jewel types in a set; count stones whose char is in the set.
// O(J + S).

import java.util.*;

public class JewelsAndStones {

    public static int numJewelsInStones(String jewels, String stones) {
        Set<Character> jewelSet = new HashSet<>();
        for (char c : jewels.toCharArray()) jewelSet.add(c);
        int count = 0;
        for (char c : stones.toCharArray()) {
            if (jewelSet.contains(c)) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(numJewelsInStones("aA", "aAabbb")); // 3
        System.out.println(numJewelsInStones("z", "ZZ"));      // 0
    }
}
