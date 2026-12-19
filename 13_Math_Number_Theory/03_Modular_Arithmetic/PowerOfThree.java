// Problem: Power of Three (LeetCode 326)
// Link: https://leetcode.com/problems/power-of-three/
// Idea: n>0 and 3^floor(log3(n)) == n. Check via loop or max-int trick.
// O(log n).

public class PowerOfThree {

    public static boolean isPowerOfThree(int n) {
        if (n <= 0) return false;
        // largest power of 3 in int range is 3^19 = 1162261467
        return 1162261467 % n == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfThree(27));    // true
        System.out.println(isPowerOfThree(0));     // false
        System.out.println(isPowerOfThree(-3));    // false
    }
}
