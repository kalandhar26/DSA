// Problem: Word Ladder (LeetCode 127)
// Link: https://leetcode.com/problems/word-ladder/
// Idea: BFS where each "move" changes one letter to form another word in the
// dictionary. beginWord -> endWord in fewest single-letter changes.
// Bidirectional BFS is faster; plain BFS shown here. O(26 * L * dict).

import java.util.*;

public class WordLadder {

    public static int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        Queue<String> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.offer(beginWord);
        visited.add(beginWord);
        int steps = 1;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String cur = q.poll();
                if (cur.equals(endWord)) return steps;
                char[] arr = cur.toCharArray();
                for (int j = 0; j < arr.length; j++) {
                    char old = arr[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;
                        arr[j] = c;
                        String next = new String(arr);
                        if (dict.contains(next) && visited.add(next)) {
                            q.offer(next);
                        }
                    }
                    arr[j] = old;
                }
            }
            steps++;
        }
        return 0;
    }

    public static void main(String[] args) {
        List<String> dict = Arrays.asList("hot","dot","dog","lot","log","cog");
        System.out.println(ladderLength("hit", "cog", dict)); // 5
        System.out.println(ladderLength("hit", "xyz", dict)); // 0
    }
}
