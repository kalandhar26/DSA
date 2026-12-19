// Problem: Partition Array Into Three Parts Equal Sum (LeetCode 1013)
// Link: https://leetcode.com/problems/partition-array-into-three-parts-with-equal-sum/
// Idea: If total % 3 != 0 -> impossible. Greedily cut the array into 3
// contiguous parts each summing to total/3. O(n) time, O(1) space.

public class PartitionArrayIntoThreeParts {

    public static boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for (int x : arr) total += x;
        if (total % 3 != 0) return false;
        int target = total / 3, parts = 0, sum = 0;
        for (int x : arr) {
            sum += x;
            if (sum == target) {
                parts++;
                sum = 0;
                if (parts == 3) return true;
            } else if (sum > target) {
                return false;
            }
        }
        return parts == 3;
    }

    public static void main(String[] args) {
        System.out.println(canThreePartsEqualSum(new int[]{0, 0, 0, 0}));       // true
        System.out.println(canThreePartsEqualSum(new int[]{0, 2, 1, -3, 0, 1})); // true
        System.out.println(canThreePartsEqualSum(new int[]{1, 1, 1, 2}));        // false
    }
}
