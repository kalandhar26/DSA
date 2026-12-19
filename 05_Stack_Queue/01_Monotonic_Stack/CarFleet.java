// Problem: Car Fleet (LeetCode 853)
// Link: https://leetcode.com/problems/car-fleet/
// Idea: Sort cars by position descending. A car behind can only catch up if
// it would arrive sooner; compute each car's arrival time = (targetPos - pos)/speed.
// If arrival >= previous car's arrival, it joins that fleet (arrival = max).
// Count fleets. O(n log n).

import java.util.*;

public class CarFleet {

    public static int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i;
        Arrays.sort(order, (a, b) -> position[b] - position[a]); // nearest first
        int fleets = 0;
        double prevArrival = -1;
        for (int idx : order) {
            double arrival = (double) (target - position[idx]) / speed[idx];
            if (arrival > prevArrival) {
                fleets++;
                prevArrival = arrival;
            }
        }
        return fleets;
    }

    public static void main(String[] args) {
        System.out.println(carFleet(12, new int[]{10,8,0,5,3}, new int[]{2,4,1,1,3})); // 3
        // pos9 arrives .5, pos8 .667 (new fleet), pos5 2.5 (new), pos3 7 (new),
        // pos2 arrives 2.0 < 7 -> catches pos3's fleet => 4 fleets
        System.out.println(carFleet(10, new int[]{3,5,2,8,9}, new int[]{1,2,4,3,2}));    // 4
    }
}
