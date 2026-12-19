// Problem: Word Ladder II (LeetCode 126)
// Link: https://leetcode.com/problems/word-ladder-ii/
// Idea: BFS level by level, recording ALL shortest paths. At each level,
// generate neighbors; new words go to next level, words already in current
// level extend paths (multiple predecessors allowed). Stop after reaching
// endWord's level. O(paths * 26L).

import java.util.*;

public class WordLadderII {

    public static List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> dict = new HashSet<>(wordList);
        List<List<String>> res = new ArrayList<>();
        if (!dict.contains(endWord) || beginWord.equals(endWord)) return res;
        dict.remove(beginWord);

        // BFS tracking predecessors
        Map<String, List<String>> prev = new HashMap<>();
        Set<String> frontier = new HashSet<>();
        frontier.add(beginWord);
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        boolean found = false;

        while (!frontier.isEmpty() && !found) {
            Set<String> next = new HashSet<>();
            for (String word : frontier) {
                char[] arr = word.toCharArray();
                for (int j = 0; j < arr.length; j++) {
                    char old = arr[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == old) continue;
                        arr[j] = c;
                        String nextWord = new String(arr);
                        arr[j] = old;
                        if (dict.contains(nextWord) && !visited.contains(nextWord)) {
                            prev.computeIfAbsent(nextWord, k -> new ArrayList<>()).add(word);
                            if (nextWord.equals(endWord)) found = true;
                            next.add(nextWord);
                        }
                    }
                }
            }
            visited.addAll(next);
            frontier = next;
        }
        if (!found) return res;
        // backtrack from endWord through predecessors
        buildPaths(endWord, beginWord, prev, new LinkedList<>(), res);
        return res;
    }

    private static void buildPaths(String word, String begin, Map<String, List<String>> prev,
                                   LinkedList<String> path, List<List<String>> res) {
        path.addFirst(word);
        if (word.equals(begin)) {
            res.add(new ArrayList<>(path));
        } else {
            for (String p : prev.getOrDefault(word, Collections.emptyList())) {
                buildPaths(p, begin, prev, path, res);
            }
        }
        path.removeFirst();
    }

    public static void main(String[] args) {
        List<String> dict = Arrays.asList("hot","dot","dog","lot","log","cog");
        List<List<String>> res = findLadders("hit", "cog", dict);
        for (List<String> p : res) System.out.println(p);
        // [hit, hot, dot, dog, cog]
        // [hit, hot, lot, log, cog]
    }
}
