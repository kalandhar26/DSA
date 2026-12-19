// Problem: First Unique Character in a String (LeetCode 387)
// Link: https://leetcode.com/problems/first-unique-character-in-a-string/
// Idea: Count char frequencies, then return the first char with count 1.
// O(n).

public class FirstUniqueCharacter {

    public static int firstUniqChar(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) count[c - 'a']++;
        for (int i = 0; i < s.length(); i++) {
            if (count[s.charAt(i) - 'a'] == 1) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode")); // 0 ('l')
        System.out.println(firstUniqChar("loveleetcode")); // 2 ('v')
    }
}
