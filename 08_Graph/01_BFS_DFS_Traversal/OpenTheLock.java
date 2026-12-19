// Problem: Open the Lock (LeetCode 752)
// Link: https://leetcode.com/problems/open-the-lock/
// Idea: BFS over 10^4 possible combinations; each move turns one wheel +/-1
// (with wraparound). Deadends are blocked. Return min turns or -1.
// O(10000).

import java.util.*;

public class OpenTheLock {

    public static int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));
        if (dead.contains("0000")) return -1;
        if (target.equals("0000")) return 0;
        Queue<String> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.offer("0000");
        visited.add("0000");
        int turns = 0;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String cur = q.poll();
                char[] arr = cur.toCharArray();
                for (int j = 0; j < 4; j++) {
                    for (int d = -1; d <= 1; d += 2) {
                        char old = arr[j];
                        arr[j] = (char) ('0' + (old - '0' + d + 10) % 10);
                        String next = new String(arr);
                        if (!visited.contains(next) && !dead.contains(next)) {
                            if (next.equals(target)) return turns + 1;
                            visited.add(next);
                            q.offer(next);
                        }
                        arr[j] = old;
                    }
                }
            }
            turns++;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(openLock(new String[]{"0201","0101","0102","1212","2002"}, "0202")); // 6
        System.out.println(openLock(new String[]{"8888"}, "0000")); // 0
        System.out.println(openLock(new String[]{"8887"}, "0000")); // -1
    }
}
