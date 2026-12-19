// Problem: Hamming Distance (LeetCode 461)
// Link: https://leetcode.com/problems/hamming-distance/
// Idea: XOR the two numbers; count set bits in result (Brian Kernighan).
// O(32).

public class HammingDistance {

    public static int hammingDistance(int x, int y) {
        int xor = x ^ y, count = 0;
        while (xor != 0) {
            xor &= (xor - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingDistance(1, 4)); // 2
        System.out.println(hammingDistance(0, 0)); // 0
    }
}
