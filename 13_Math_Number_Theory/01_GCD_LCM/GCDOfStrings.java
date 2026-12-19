// Problem: GCD of Strings (LeetCode 1071)
// Link: https://leetcode.com/problems/greatest-common-divisor-of-strings/
// Idea: For str1+str2 = str1*X = str2*Y, GCD string is the longest string T
// such that both are repetitions of T. Check candidate lengths dividing both.
// O(min(len) * check).

public class GCDOfStrings {

    public static String gcdOfStrings(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) return "";
        int g = gcd(str1.length(), str2.length());
        String candidate = str1.substring(0, g);
        // verify both are repetitions
        if (isRepeat(str1, candidate) && isRepeat(str2, candidate))
            return candidate;
        return "";
    }

    private static int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }

    private static boolean isRepeat(String s, String unit) {
        if (s.length() % unit.length() != 0) return false;
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) != unit.charAt(i % unit.length())) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println("'" + gcdOfStrings("ABCABC", "ABC") + "'"); // 'ABC'
        System.out.println("'" + gcdOfStrings("ABABAB", "ABAB") + "'"); // 'ABAB'
        System.out.println("'" + gcdOfStrings("LEET", "CODE") + "'");   // ''
    }
}
