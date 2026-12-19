// Problem: Run Length Encoding (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/run-length-encoding/1
// Idea: Scan the string; each run of identical chars becomes count+char.
// Build with StringBuilder. O(n).

public class RunLengthEncoding {

    public static String encode(String s) {
        StringBuilder res = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int count = 0;
            while (i < s.length() && s.charAt(i) == c) {
                count++;
                i++;
            }
            res.append(count).append(c);
        }
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(encode("wwwwaaadexxxxxxf")); // 4w3a1d6x1f
        System.out.println(encode("aabbbcccc"));        // 2a3b4c
    }
}
