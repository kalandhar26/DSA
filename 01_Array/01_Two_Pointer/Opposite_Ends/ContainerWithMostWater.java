// Problem: Container With Most Water (LeetCode 11)
// Link: https://leetcode.com/problems/container-with-most-water/
// Idea: Area = width * min(height). Start pointers at both ends (max width).
// Always move the pointer at the SHORTER side inward — the taller side can
// never produce a bigger area. O(n) time, O(1) space.

public class ContainerWithMostWater {

    public static int maxArea(int[] height) {
        int left = 0, right = height.length - 1, best = 0;
        while (left < right) {
            int area = (right - left) * Math.min(height[left], height[right]);
            best = Math.max(best, area);
            if (height[left] < height[right]) left++;
            else right--;
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7})); // 49
    }
}
