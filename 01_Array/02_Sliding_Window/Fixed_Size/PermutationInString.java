// Problem: Permutation in String (LeetCode 567)
// Link: https://leetcode.com/problems/permutation-in-string/
// Idea: A permutation of s1 is an anagram of length s1.length inside s2.
// Slide a fixed window of size s1.length over s2 and compare character
// counts. O(n * alphabet) with count arrays, or O(n) incremental.

public class PermutationInString {

    public static boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n > m) return false;
        int[] need = new int[26], have = new int[26];
        for (int i = 0; i < n; i++) need[s1.charAt(i) - 'a']++;
        for (int i = 0; i < n; i++) have[s2.charAt(i) - 'a']++;
        if (matches(need, have)) return true;
        for (int i = n; i < m; i++) {
            have[s2.charAt(i) - 'a']++;
            have[s2.charAt(i - n) - 'a']--;
            if (matches(need, have)) return true;
        }
        return false;
    }

    static boolean matches(int[] need, int[] have) {
        for (int i = 0; i < 26; i++) if (need[i] != have[i]) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(checkInclusion("ab", "eidbaooo"));     // true
        System.out.println(checkInclusion("ab", "eidboaoo"));     // false
    }
}
