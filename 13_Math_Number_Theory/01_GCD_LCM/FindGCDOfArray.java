// Problem: Find GCD of Array (LeetCode 1252)
// Link: https://leetcode.com/problems/greatest-common-divisor-of-array/
// Idea: GCD of array = GCD of all elements; also equals GCD(min, max) since
// GCD divides differences — gcd of extremes suffices. O(n).

public class FindGCDOfArray {

    public static int findGCD(int[] nums) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int x : nums) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        return gcd(min, max);
    }

    private static int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(findGCD(new int[]{2,4,6,8,12})); // 2
        System.out.println(findGCD(new int[]{7,5,21}));     // 1
    }
}
