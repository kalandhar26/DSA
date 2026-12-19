// Problem: Smallest Window Containing All Characters of Another (GFG)
// Link: https://www.geeksforgeeks.org/problems/smallest-window-in-a-string-containing-all-the-characters-of-another-string-1587115621/1
// Idea: Need every distinct char of `pat` inside `str`. Expand right
// tracking counts + how many pattern chars are "satisfied"; once all are
// covered, shrink left while coverage holds. O(n).

import java.util.*;

public class SmallestWindowContainingAllCharacters {

    public static String smallestWindow(String str, String pat) {
        Map<Character, Integer> need = new HashMap<>();
        for (char c : pat.toCharArray()) need.merge(c, 1, Integer::sum);
        int required = need.size();
        Map<Character, Integer> have = new HashMap<>();
        int formed = 0, left = 0, bestLen = Integer.MAX_VALUE, start = -1;
        for (int right = 0; right < str.length(); right++) {
            char c = str.charAt(right);
            if (need.containsKey(c)) {
                have.merge(c, 1, Integer::sum);
                if (have.get(c).equals(need.get(c))) formed++;
            }
            while (formed == required) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    start = left;
                }
                char out = str.charAt(left++);
                if (need.containsKey(out)) {
                    have.merge(out, -1, Integer::sum);
                    if (have.get(out) < need.get(out)) formed--;
                }
            }
        }
        return start == -1 ? "-1" : str.substring(start, start + bestLen);
    }

    public static void main(String[] args) {
        System.out.println(smallestWindow("this is a test string", "test")); // "test"
        System.out.println(smallestWindow("geeksforgeeks", "frog"));         // "forge"
    }
}
