// Problem: Trapping Rain Water (LeetCode 42)
// Link: https://leetcode.com/problems/trapping-rain-water/
// Idea: Water at i = min(maxLeft, maxRight) - height[i]. Two pointers from
// both ends tracking maxes — the smaller side's max bounds the water.
// O(n), O(1).

public class TrappingRainWater {

    public static int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int maxLeft = 0, maxRight = 0, water = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                maxLeft = Math.max(maxLeft, height[left]);
                water += maxLeft - height[left];
                left++;
            } else {
                maxRight = Math.max(maxRight, height[right]);
                water += maxRight - height[right];
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        System.out.println(trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1})); // 6
        System.out.println(trap(new int[]{4, 2, 0, 3, 2, 5}));               // 9
    }
}
