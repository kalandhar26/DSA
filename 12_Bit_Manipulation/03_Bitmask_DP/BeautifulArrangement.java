// Problem: Beautiful Arrangement (LeetCode 526)
// Link: https://leetcode.com/problems/beautiful-arrangement/
// Idea: perm[i] (1-indexed) must be divisible by i or i divisible by perm[i].
// Place numbers row by row with bitmask of used; check divisibility.
// O(n!).

public class BeautifulArrangement {

    private int count = 0;

    public int countArrangement(int n) {
        backtrack(n, 1, 0);
        return count;
    }

    private void backtrack(int n, int pos, int mask) {
        if (pos > n) {
            count++;
            return;
        }
        for (int num = 1; num <= n; num++) {
            if ((mask & (1 << num)) != 0) continue;
            if (num % pos == 0 || pos % num == 0) {
                backtrack(n, pos + 1, mask | (1 << num));
            }
        }
    }

    public static void main(String[] args) {
        BeautifulArrangement b = new BeautifulArrangement();
        System.out.println(b.countArrangement(4)); // 8
    }
}
