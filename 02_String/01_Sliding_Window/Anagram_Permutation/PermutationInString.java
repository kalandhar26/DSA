// Problem: Permutation in String (LeetCode 567)
// Link: https://leetcode.com/problems/permutation-in-string/
// Idea: Does s2 contain a permutation of s1? Slide a window of size
// s1.length over s2 comparing char counts. O(n).

public class PermutationInString {

    public static boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n > m) return false;
        int[] need = new int[26], have = new int[26];
        for (int i = 0; i < n; i++) {
            need[s1.charAt(i) - 'a']++;
            have[s2.charAt(i) - 'a']++;
        }
        if (matches(need, have)) return true;
        for (int i = n; i < m; i++) {
            have[s2.charAt(i) - 'a']++;
            have[s2.charAt(i - n) - 'a']--;
            if (matches(need, have)) return true;
        }
        return false;
    }

    static boolean matches(int[] a, int[] b) {
        for (int i = 0; i < 26; i++) if (a[i] != b[i]) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(checkInclusion("ab", "eidbaooo")); // true
        System.out.println(checkInclusion("ab", "eidboaoo")); // false
    }
}
