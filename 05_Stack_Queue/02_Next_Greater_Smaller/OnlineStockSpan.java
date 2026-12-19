// Problem: Online Stock Span (LeetCode 901)
// Link: https://leetcode.com/problems/online-stock-span/
// Idea: For each price, span = consecutive days back with price <= today.
// Monotonic stack of (price, span): pop smaller prices accumulating their
// spans. O(1) amortized per call.

import java.util.*;

public class OnlineStockSpan {

    static class StockSpanner {
        // stack entries: [price, span]
        private final Deque<int[]> stack = new ArrayDeque<>();

        int next(int price) {
            int span = 1;
            while (!stack.isEmpty() && stack.peek()[0] <= price) {
                span += stack.pop()[1];
            }
            stack.push(new int[]{price, span});
            return span;
        }
    }

    public static void main(String[] args) {
        StockSpanner ss = new StockSpanner();
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        for (int p : prices) System.out.print(ss.next(p) + " ");
        System.out.println(); // 1 1 1 2 1 4 6
    }
}
