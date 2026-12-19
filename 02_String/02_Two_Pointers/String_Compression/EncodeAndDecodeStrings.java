// Problem: Encode and Decode Strings (LeetCode 271)
// Link: https://leetcode.com/problems/encode-and-decode-strings/
// Idea: Prefix each string with its length + '#' so the decoder knows
// exactly where each string ends — handles spaces and special chars.
// O(total chars).

import java.util.*;

public class EncodeAndDecodeStrings {

    public static String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String s : strs) sb.append(s.length()).append('#').append(s);
        return sb.toString();
    }

    public static List<String> decode(String s) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int j = s.indexOf('#', i);
            int len = Integer.parseInt(s.substring(i, j));
            res.add(s.substring(j + 1, j + 1 + len));
            i = j + 1 + len;
        }
        return res;
    }

    public static void main(String[] args) {
        List<String> strs = Arrays.asList("lint", "code", "love you");
        String enc = encode(strs);
        System.out.println(enc);
        System.out.println(decode(enc)); // [lint, code, love you]
    }
}
