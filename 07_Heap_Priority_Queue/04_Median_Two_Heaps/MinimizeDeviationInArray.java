// Problem: Minimize Deviation in Array (LeetCode 2033)
// Link: https://leetcode.com/problems/minimize-deviation-in-array/
// Idea: Deviation = max-min. Transform: replace odd x by 2x (only operation
// allowed is x -> 2x for odd). Key insight: keep halving evens until all odd —
// then all values only grow by doubling odds. Use max-heap; repeatedly
// halve the current max (even) until all odd, tracking min deviation.
// Equivalent simpler: max-heap, pop max, if even push /2; if odd record
// deviation = max - min... Standard solution below.
// O(n log(max)).

import java.util.*;

public class MinimizeDeviationInArray {

    public static int minimumDeviation(int[] nums) {
        // Step 1: make every number even by doubling odds -> all operations
        // become "halve" on a max-heap. Track min possible deviation.
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int min = Integer.MAX_VALUE;
        for (int x : nums) {
            if (x % 2 == 1) x *= 2;
            maxHeap.offer(x);
            min = Math.min(min, x);
        }
        int ans = Integer.MAX_VALUE;
        while (true) {
            int mx = maxHeap.poll();
            ans = Math.min(ans, mx - min);
            if (mx % 2 == 1) break;      // can't halve odd -> stop
            int half = mx / 2;
            min = Math.min(min, half);
            maxHeap.offer(half);
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(minimumDeviation(new int[]{10,4,3,1,1}));
        System.out.println(minimumDeviation(new int[]{5,6,8}));
    }
}
