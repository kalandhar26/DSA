// Problem: Smallest Sufficient Team (LeetCode 1125)
// Link: https://leetcode.com/problems/smallest-sufficient-team/
// Idea: Each skill is a bit; each person covers a skill-mask. Need min people
// whose OR covers all skills. DP over (person index, covered mask):
// dp[i][mask] = min team size from person i covering mask. O(people * 2^skills).

import java.util.*;

public class SmallestSufficientTeam {

    public static int[] smallestSufficientTeam(String[] reqSkills, List<List<String>> people) {
        Map<String, Integer> skillId = new HashMap<>();
        int s = reqSkills.length;
        for (int i = 0; i < s; i++) skillId.put(reqSkills[i], i);
        int[] masks = new int[people.size()];
        for (int i = 0; i < people.size(); i++) {
            int m = 0;
            for (String sk : people.get(i)) m |= 1 << skillId.get(sk);
            masks[i] = m;
        }
        int full = (1 << s) - 1;
        int n = people.size();
        // dp[i][mask] = min people needed from index i to cover `mask`
        int[][] dp = new int[n + 1][1 << s];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE / 4);
        dp[n][full] = 0; // base: nothing left to cover
        for (int i = n - 1; i >= 0; i--) {
            for (int mask = 0; mask <= full; mask++) {
                // option: skip person i
                dp[i][mask] = dp[i + 1][mask];
                // option: take person i
                int nmask = mask | masks[i];
                dp[i][mask] = Math.min(dp[i][mask], 1 + dp[i + 1][nmask]);
            }
        }
        // reconstruct
        List<Integer> team = new ArrayList<>();
        int mask = 0;
        for (int i = 0; i < n && mask != full; i++) {
            if (dp[i][mask] == 1 + dp[i + 1][mask | masks[i]]) {
                team.add(i);
                mask |= masks[i];
            }
        }
        return team.stream().mapToInt(x -> x).toArray();
    }

    public static void main(String[] args) {
        String[] req = {"java","nodejs","reactjs"};
        List<List<String>> people = Arrays.asList(
            Arrays.asList("java"),
            Arrays.asList("nodejs"),
            Arrays.asList("reactjs"),
            Arrays.asList("java","nodejs"),
            Arrays.asList("reactjs"),
            Arrays.asList("java","reactjs"),
            Arrays.asList("nodejs","reactjs")
        );
        System.out.println(Arrays.toString(smallestSufficientTeam(req, people))); // 3 people e.g. [0,1,2] or [3,4,6]
    }
}
