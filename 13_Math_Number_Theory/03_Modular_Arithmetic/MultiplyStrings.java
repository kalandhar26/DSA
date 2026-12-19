// Problem: Multiply Strings (LeetCode 43)
// Link: https://leetcode.com/problems/multiply-strings/
// Idea: Grade-school multiplication — result[i+j] += num1[i]*num2[j] with
// carry propagation. Handle signs. O(m*n).

public class MultiplyStrings {

    public static String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        boolean neg = (num1.charAt(0) == '-') != (num2.charAt(0) == '-');
        if (num1.charAt(0) == '-') num1 = num1.substring(1);
        if (num2.charAt(0) == '-') num2 = num2.substring(1);
        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                res[i + j + 1] += (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
            }
        }
        // carry propagate
        for (int i = res.length - 1; i > 0; i--) {
            res[i - 1] += res[i] / 10;
            res[i] %= 10;
        }
        StringBuilder sb = new StringBuilder();
        if (neg) sb.append('-');
        int i = 0;
        while (i < res.length && res[i] == 0) i++;
        for (; i < res.length; i++) sb.append(res[i]);
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(multiply("123", "456"));    // 56088
        System.out.println(multiply("-12", "3"));      // -36
        System.out.println(multiply("0", "5"));       // 0
    }
}
