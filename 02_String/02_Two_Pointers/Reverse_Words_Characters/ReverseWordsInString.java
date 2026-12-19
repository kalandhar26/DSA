// Problem: Reverse Words in a String (LeetCode 151)
// Link: https://leetcode.com/problems/reverse-words-in-a-string/
// Idea: Trim, split on whitespace, reverse the word order, join with single
// spaces. O(n).

import java.util.*;

public class ReverseWordsInString {

    public static String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        Collections.reverse(Arrays.asList(words));
        return String.join(" ", words);
    }

    public static void main(String[] args) {
        System.out.println(reverseWords("the sky is blue"));        // blue is sky the
        System.out.println(reverseWords("  hello world  "));       // world hello
        System.out.println(reverseWords("a good   example"));      // example good a
    }
}
