// Problem: Sum of Two Integers (LeetCode 371)
// Link: https://leetcode.com/problems/sum-of-two-integers/
// Idea: No + or - operators. a+b = a^b (sum without carry) + (a&b)<<1
// (carry). Iterate until carry==0. O(32).

public class SumOfTwoIntegers {

    public static int getSum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(getSum(2, 3));   // 5
        System.out.println(getSum(-1, 1));  // 0
    }
}
