// Problem: Largest Rectangle in Histogram (LeetCode 84)
// Link: https://leetcode.com/problems/largest-rectangle-in-histogram/
// Idea: Monotonic increasing stack of indices. When a shorter bar arrives,
// pop taller bars — each popped bar's rectangle = height * width to nearest
// smaller on both sides. O(n).

import java.util.*;

public class LargestRectangleInHistogram {

    public static int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>(); // indices, increasing heights
        int best = 0;
        for (int i = 0; i <= heights.length; i++) {
            int h = i == heights.length ? 0 : heights[i]; // sentinel
            while (!stack.isEmpty() && heights[stack.peek()] > h) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                best = Math.max(best, height * width);
            }
            stack.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(largestRectangleArea(new int[]{2, 1, 5, 6, 2, 3})); // 10
        System.out.println(largestRectangleArea(new int[]{2, 4}));            // 4
    }
}
