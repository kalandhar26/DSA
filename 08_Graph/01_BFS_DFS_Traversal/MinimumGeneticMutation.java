// Problem: Minimum Genetic Mutation (LeetCode 433)
// Link: https://leetcode.com/problems/minimum-genetic-mutation/
// Idea: BFS where each "move" changes exactly ONE character of the gene to
// another valid gene in the bank. First time we reach endGene = min steps.
// O(bank * geneLen).

import java.util.*;

public class MinimumGeneticMutation {

    public static int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> valid = new HashSet<>(Arrays.asList(bank));
        if (!valid.contains(endGene)) return -1;
        if (startGene.equals(endGene)) return 0;
        Queue<String> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.offer(startGene);
        visited.add(startGene);
        int steps = 0;
        char[] genes = {'A', 'C', 'G', 'T'};
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String cur = q.poll();
                if (cur.equals(endGene)) return steps;
                char[] arr = cur.toCharArray();
                for (int j = 0; j < 8; j++) {
                    char old = arr[j];
                    for (char g : genes) {
                        if (g == old) continue;
                        arr[j] = g;
                        String next = new String(arr);
                        if (valid.contains(next) && visited.add(next)) {
                            q.offer(next);
                        }
                    }
                    arr[j] = old;
                }
            }
            steps++;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(minMutation("AACCGGTT", "AACCGGTA",
            new String[]{"AACCGGTA"})); // 1
        System.out.println(minMutation("AACCGGTT", "AAACCCGG",
            new String[]{"AACCGGTA","AAACCCGA","AAACCCTA","AACCCTAA","AACCCAAA"})); // -1
    }
}
