// Problem: Find Peak Element (LeetCode 162)
// Link: https://leetcode.com/problems/find-peak-element/
// Idea: Binary search on "slope". If nums[mid] < nums[mid+1] a peak exists
// to the right; else to the left. O(log n).

public class FindPeakElement {

    public static int findPeakElement(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < nums[mid + 1]) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {
        System.out.println(findPeakElement(new int[]{1, 2, 3, 1}));   // 2
        System.out.println(findPeakElement(new int[]{1, 2, 1, 3, 5, 6, 4})); // 5
    }
}
