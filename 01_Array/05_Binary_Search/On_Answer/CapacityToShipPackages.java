// Problem: Capacity To Ship Packages Within D Days (LeetCode 1011)
// Link: https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/
// Idea: Binary search on ship capacity. For capacity c, greedily load days;
// feasible if days needed <= d. Smallest feasible capacity wins.
// O(n log sum).

public class CapacityToShipPackages {

    public static int shipWithinDays(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w);   // must carry heaviest single package
            hi += w;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (daysNeeded(weights, mid) <= days) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    static int daysNeeded(int[] weights, int cap) {
        int days = 1, load = 0;
        for (int w : weights) {
            if (load + w > cap) {
                days++;
                load = 0;
            }
            load += w;
        }
        return days;
    }

    public static void main(String[] args) {
        System.out.println(shipWithinDays(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 5)); // 15
    }
}
