// Problem: Find a Peak Element II (LeetCode 1901)
// Link: https://leetcode.com/problems/find-a-peak-element-ii/
// Idea: Binary search on rows. For mid row find its max column c1, for
// mid+1 row its max column c2. If mat[mid][c1] < mat[mid+1][c2] a peak
// exists below -> go down, else go up. In the final row do a 1D peak search.
// O(m log n).

public class FindPeakElementII {

    public static int[] findPeakGrid(int[][] mat) {
        int lo = 0, hi = mat.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            int c1 = argmax(mat[mid]);
            int c2 = argmax(mat[mid + 1]);
            if (mat[mid][c1] < mat[mid + 1][c2]) lo = mid + 1;
            else hi = mid;
        }
        return new int[]{lo, peakInRow(mat[lo])};
    }

    static int argmax(int[] row) {
        int best = 0;
        for (int j = 1; j < row.length; j++)
            if (row[j] > row[best]) best = j;
        return best;
    }

    // 1D peak within the row (treat out-of-bounds as -inf)
    static int peakInRow(int[] row) {
        int n = row.length;
        for (int j = 0; j < n; j++) {
            int left = j == 0 ? Integer.MIN_VALUE : row[j - 1];
            int right = j == n - 1 ? Integer.MIN_VALUE : row[j + 1];
            if (row[j] > left && row[j] > right) return j;
        }
        return 0;
    }

    public static void main(String[] args) {
        int[][] mat = {{10, 20, 15}, {21, 30, 12}, {15, 10, 26}};
        int[] p = findPeakGrid(mat);
        System.out.println(p[0] + ", " + p[1]); // 1, 1  (value 30)
    }
}
