// Problem: Decode Ways (LeetCode 91)
// Link: https://leetcode.com/problems/decode-ways/
// Idea: dp[i] = ways to decode s[:i]. Single digit valid if '1'-'9'; two-digit
// valid if '10'-'26'. dp[i] = (valid1 ? dp[i-1] : 0) + (valid2 ? dp[i-2] : 0).
// Leading '0' invalid. O(n).

public class DecodeWays {

    public static int numDecodings(String s) {
        if (s.isEmpty() || s.charAt(0) == '0') return 0;
        int prev2 = 1, prev1 = 1; // dp[0]=1 (empty), dp[1]=1
        for (int i = 2; i <= s.length(); i++) {
            int cur = 0;
            int single = s.charAt(i - 1) - '0';
            int pair = (s.charAt(i - 2) - '0') * 10 + single;
            if (single >= 1 && single <= 9) cur += prev1;
            if (pair >= 10 && pair <= 26) cur += prev2;
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(numDecodings("12"));    // 2 (1,2 / 12)
        System.out.println(numDecodings("226"));   // 3
        System.out.println(numDecodings("06"));    // 0
        System.out.println(numDecodings("10"));    // 1
    }
}
