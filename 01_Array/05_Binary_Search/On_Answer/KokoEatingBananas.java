// Problem: Koko Eating Bananas (LeetCode 875)
// Link: https://leetcode.com/problems/koko-eating-bananas/
// Idea: Binary search on ANSWER (bananas/hour k). For a given k, check if
// all piles finish within h hours: sum(ceil(pile/k)) <= h. Feasibility is
// monotonic in k -> binary search smallest feasible k. O(n log max).

public class KokoEatingBananas {

    public static int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 0;
        for (int p : piles) hi = Math.max(hi, p);
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canFinish(piles, mid, h)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    static boolean canFinish(int[] piles, int k, int h) {
        long hours = 0;
        for (int p : piles) {
            hours += (p + k - 1) / k; // ceil(p/k)
            if (hours > h) return false;
        }
        return hours <= h;
    }

    public static void main(String[] args) {
        System.out.println(minEatingSpeed(new int[]{3, 6, 7, 11}, 8)); // 4
    }
}
