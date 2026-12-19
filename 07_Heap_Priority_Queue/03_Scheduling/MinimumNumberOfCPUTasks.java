// Problem: Minimum Number of CPU Tasks (LeetCode 1834)
// Link: https://leetcode.com/problems/minimum-number-of-cpu-interruption-needed/
// Idea: Each task takes 1 unit. Idle needed only when the most frequent
// remaining task is still in cooldown. Formula approach:
// idle = sum over chars of max(0, freq - (maxFreq-1)*(n+1) - (maxFreq-1)).
// Simpler heap simulation also works; here we use the gap formula.
// O(n).

import java.util.*;

public class MinimumNumberOfCPUTasks {

    public static int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> freq = new HashMap<>();
        for (char t : tasks) freq.merge(t, 1, Integer::sum);

        int maxFreq = 0, secondFreq = 0;
        for (int f : freq.values()) {
            if (f > maxFreq) {
                secondFreq = maxFreq;
                maxFreq = f;
            } else if (f > secondFreq) {
                secondFreq = f;
            }
        }
        int numMax = 0;
        for (int f : freq.values()) if (f == maxFreq) numMax++;

        // frame = (maxFreq-1)*(n+1) + numMax  slots needed for max-freq tasks
        int frame = (maxFreq - 1) * (n + 1) + numMax;
        return Math.max(tasks.length, frame);
    }

    public static void main(String[] args) {
        System.out.println(leastInterval(new char[]{'A','A','A','B','B','B'}, 2)); // 8
        System.out.println(leastInterval(new char[]{'A','A','A','A','B','B','B'}, 3)); // 12
        System.out.println(leastInterval(new char[]{'A','B','C'}, 0)); // 3
    }
}
