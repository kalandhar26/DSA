// Problem: Sort by Parity (GeeksforGeeks variant of Sort Array By Parity)
// Link: https://leetcode.com/problems/sort-array-by-parity/
// Idea: Same-direction compaction — write evens to the front as you scan.
// Equivalent to SortArrayByParity.java in Opposite_Ends; shown here with the
// read/write pointer formulation.
// O(n) time, O(1) space.

public class SortByParity {

    public static int[] sortArrayByParity(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] % 2 == 0) {
                int tmp = nums[write];
                nums[write] = nums[read];
                nums[read] = tmp;
                write++;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {3, 1, 2, 4};
        for (int x : sortArrayByParity(nums)) System.out.print(x + " ");
        System.out.println(); // even numbers first, e.g. 2 4 3 1
    }
}
