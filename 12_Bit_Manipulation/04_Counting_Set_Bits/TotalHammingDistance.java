// Problem: Total Hamming Distance (LeetCode 477)
// Link: https://leetcode.com/problems/total-hamming-distance/
// Idea: Per bit position, if k numbers have bit=1, pairs differing at that
// bit = k*(n-k). Sum over 32 bits. O(32n).

public class TotalHammingDistance {

    public static int totalHammingDistance(int[] nums) {
        int n = nums.length, total = 0;
        for (int bit = 0; bit < 32; bit++) {
            int ones = 0;
            for (int num : nums) {
                if (((num >> bit) & 1) == 1) ones++;
            }
            total += ones * (n - ones);
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(totalHammingDistance(new int[]{4,14,2})); // 6
    }
}
