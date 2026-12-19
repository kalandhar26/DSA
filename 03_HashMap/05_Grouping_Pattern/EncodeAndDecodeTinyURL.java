// Problem: Encode and Decode TinyURL (LeetCode 535)
// Link: https://leetcode.com/problems/encode-and-decode-tinyurl/
// Idea: Map long URL -> short code (counter base-62) and back. encode()
// stores mapping, decode() looks it up. O(1) per op.

import java.util.*;

public class EncodeAndDecodeTinyURL {

    static class TinyURL {
        private final Map<String, String> map = new HashMap<>();
        private int counter = 0;
        private static final String CHARS =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        private static final String HOST = "http://tinyurl.com/";

        String encode(String longUrl) {
            String code = toBase62(counter++);
            String shortUrl = HOST + code;
            map.put(shortUrl, longUrl);
            return shortUrl;
        }

        String decode(String shortUrl) {
            return map.get(shortUrl);
        }

        private String toBase62(int num) {
            StringBuilder sb = new StringBuilder();
            do {
                sb.append(CHARS.charAt(num % 62));
                num /= 62;
            } while (num > 0);
            return sb.reverse().toString();
        }
    }

    public static void main(String[] args) {
        TinyURL t = new TinyURL();
        String short1 = t.encode("https://leetcode.com/problems/design-tinyurl");
        String short2 = t.encode("https://leetcode.com/");
        System.out.println(short1);
        System.out.println(t.decode(short1)); // original long URL
        System.out.println(t.decode(short2));
    }
}
