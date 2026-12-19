// Problem: Longest Nice Substring (LeetCase 1763)
// Link: https://leetcode.com/problems/longest-nice-substring/
// Idea: A substring is "nice" if for every lowercase letter present, the
// uppercase is too (and vice versa). Track counts of lower/upper per letter;
// a window is nice when all 26 letter-pairs have equal presence.
// Expand right; when a mismatch pair exists, shrink left until fixed.
// O(n * 26) — fine for constraints.

public class LongestNiceSubstring {

    public static String longestNiceSubstring(String s) {
        int n = s.length(), best = 0, start = 0;
        int[] lower = new int[26], upper = new int[26];
        int left = 0;
        for (int right = 0; right < n; right++) {
            char c = s.charAt(right);
            if (Character.isLowerCase(c)) lower[c - 'a']++;
            else upper[c - 'A']++;
            // shrink until every present letter has its pair present
            while (!isNice(lower, upper)) {
                char out = s.charAt(left++);
                if (Character.isLowerCase(out)) lower[out - 'a']--;
                else upper[out - 'A']--;
            }
            if (right - left + 1 > best) {
                best = right - left + 1;
                start = left;
            }
        }
        return s.substring(start, start + best);
    }

    static boolean isNice(int[] lower, int[] upper) {
        for (int i = 0; i < 26; i++) {
            if ((lower[i] > 0) != (upper[i] > 0)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(longestNiceSubstring("YazaAYa"));   // "aAa"
        System.out.println(longestNiceSubstring("dA"));        // "dA"
    }
}
