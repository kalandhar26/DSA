// Problem: Happy Number — linked-list cycle view (LeetCode 202)
// Link: https://leetcode.com/problems/happy-number/
// Idea: digit-square-sum sequence either reaches 1 or loops. Floyd's cycle
// detection finds the loop with O(1) space (vs HashSet O(log n) space).
// O(log n) time.

public class HappyNumber {

    static int digitSquareSum(int n) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }

    public static boolean isHappy(int n) {
        int slow = n, fast = n;
        do {
            slow = digitSquareSum(slow);
            fast = digitSquareSum(digitSquareSum(fast));
        } while (slow != fast);
        return slow == 1;
    }

    public static void main(String[] args) {
        System.out.println(isHappy(19)); // true
        System.out.println(isHappy(2));  // false
    }
}
