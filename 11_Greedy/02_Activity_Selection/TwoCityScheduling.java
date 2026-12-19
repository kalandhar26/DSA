// Problem: Two City Scheduling (LeetCode 1029)
// Link: https://leetcode.com/problems/two-city-scheduling/
// Idea: Each person flies to A or B; exactly n to each city. Cost of choosing
// B over A for person i = costs[i][1] - costs[i][0]. Sort by this diff;
// first n go to A (cheapest-A), rest to B. O(n log n).

import java.util.*;

public class TwoCityScheduling {

    public static int twoCitySchedCost(int[][] costs) {
        int n = costs.length / 2;
        // diff[i] = costs[i][0] - costs[i][1]; send the n people with the
        // LARGEST diff to city B (they save the most vs flying to A)
        Integer[] order = new Integer[costs.length];
        for (int i = 0; i < costs.length; i++) order[i] = i;
        Arrays.sort(order, (a, b) ->
            Integer.compare(costs[b][0] - costs[b][1], costs[a][0] - costs[a][1]));
        int total = 0;
        for (int i = 0; i < n; i++) {
            int p = order[i];
            total += costs[p][1]; // to B
        }
        for (int i = n; i < 2 * n; i++) {
            int p = order[i];
            total += costs[p][0]; // to A
        }
        return total;
    }

    public static void main(String[] args) {
        int[][] costs = {{10,20},{30,200},{400,50},{30,20}};
        System.out.println(twoCitySchedCost(costs)); // 110
    }
}
