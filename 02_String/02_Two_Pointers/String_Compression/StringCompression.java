// Problem: String Compression (LeetCode 443)
// Link: https://leetcode.com/problems/string-compression/
// Idea: In-place run-length encoding. Read pointer scans runs; write pointer
// emits char + count digits (if count > 1). Return new length. O(n).

public class StringCompression {

    public static int compress(char[] chars) {
        int write = 0;
        for (int read = 0; read < chars.length;) {
            char c = chars[read];
            int count = 0;
            while (read < chars.length && chars[read] == c) {
                read++;
                count++;
            }
            chars[write++] = c;
            if (count > 1) {
                for (char d : Integer.toString(count).toCharArray())
                    chars[write++] = d;
            }
        }
        return write;
    }

    public static void main(String[] args) {
        char[] chars = "aabcccccaaa".toCharArray();
        int len = compress(chars);
        System.out.println(new String(chars, 0, len)); // a2b1c5a3
    }
}
