// Problem: Job Sequencing Problem (GFK — max profit in slots)
// Link: https://www.geeksforgeeks.org/job-sequencing-problem/
// Idea: Each job has deadline + profit, takes 1 slot. Greedy: sort by profit
// desc; place each job at the LATEST free slot <= its deadline (DSU "parent"
// trick or boolean array). O(n^2) simple / O(n a) optimized.
// Here: boolean-slot greedy O(n^2).

import java.util.*;

public class JobSequencingProblem {

    static class Job {
        int deadline, profit;
        Job(int d, int p) { deadline = d; profit = p; }
    }

    public static int maxProfit(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit); // profit desc
        int maxDeadline = 0;
        for (Job j : jobs) maxDeadline = Math.max(maxDeadline, j.deadline);
        boolean[] slot = new boolean[maxDeadline + 1];
        int profit = 0;
        for (Job j : jobs) {
            // find latest free slot <= deadline
            for (int t = j.deadline; t >= 1; t--) {
                if (!slot[t]) {
                    slot[t] = true;
                    profit += j.profit;
                    break;
                }
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        Job[] jobs = {
            new Job(2, 100), new Job(1, 19), new Job(2, 27),
            new Job(1, 25), new Job(3, 15)
        };
        System.out.println(maxProfit(jobs)); // 142 (jobs 100@2, 25@1, 17? -> 100+25+15=140? or 100+27+15=142)
    }
}
