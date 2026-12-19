// Problem: Reverse Words in a String III (LeetCode 557)
// Link: https://leetcode.com/problems/reverse-words-in-a-string-iii/
// Idea: Reverse each word individually, keep word order and single spaces.
// Split on space, reverse each token, rejoin. O(n).

public class ReverseWordsInStringIII {

    public static String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            res.append(new StringBuilder(words[i]).reverse());
            if (i < words.length - 1) res.append(' ');
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseWords("Let's take LeetCode contest"));
        // "s'teL ekat edoCteeL tsetnoc"
    }
}
