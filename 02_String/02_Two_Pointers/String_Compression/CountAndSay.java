// Problem: Count and Say (LeetCode 38)
// Link: https://leetcode.com/problems/count-and-say/
// Idea: Iterate n-1 times: read the current string as runs and write
// "count + digit" for each run. O(n * length).

public class CountAndSay {

    public static String countAndSay(int n) {
        String cur = "1";
        for (int i = 1; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            int j = 0;
            while (j < cur.length()) {
                char c = cur.charAt(j);
                int count = 0;
                while (j < cur.length() && cur.charAt(j) == c) {
                    count++;
                    j++;
                }
                sb.append(count).append(c);
            }
            cur = sb.toString();
        }
        return cur;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) System.out.println(i + ": " + countAndSay(i));
        // 1:1 2:11 3:21 4:1211 5:111221
    }
}
