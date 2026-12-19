// Problem: Smallest Even Multiple (LC 2413)
// Link: https://leetcode.com/problems/smallest-even-multiple/
// Idea: If n even -> n; if odd -> 2n. O(1).

public class SmallestEvenMultiple {

    public static int smallestEvenMultiple(int n) {
        return n % 2 == 0 ? n : 2 * n;
    }

    public static void main(String[] args) {
        System.out.println(smallestEvenMultiple(5));  // 10
        System.out.println(smallestEvenMultiple(6));  // 6
    }
}
