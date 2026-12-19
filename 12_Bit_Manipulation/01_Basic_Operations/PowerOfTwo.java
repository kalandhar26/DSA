// Problem: Power of Two (LeetCode 231)
// Link: https://leetcode.com/problems/power-of-two/
// Idea: n is power of 2 iff n>0 and n&(n-1)==0 (single set bit).
// O(1).

public class PowerOfTwo {

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(16));  // true
        System.out.println(isPowerOfTwo(218)); // false
        System.out.println(isPowerOfTwo(0));   // false
    }
}
