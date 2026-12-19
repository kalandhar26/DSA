// Problem: Kth Smallest Element in a Sorted Matrix (LeetCode 378)
// Link: https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
// Idea: Rows and columns are sorted. Binary search on the VALUE range
// [min, max]: count elements <= mid by walking from bottom-left (O(n) per
// check). O(n log(range)).

public class KthSmallestInSortedMatrix {

    public static int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int lo = matrix[0][0], hi = matrix[n - 1][n - 1];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countLE(matrix, mid) < k) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    // count elements <= target; start bottom-left, move up if too big,
    // right if small enough
    private static int countLE(int[][] m, int target) {
        int n = m.length, count = 0;
        int r = n - 1, c = 0;
        while (r >= 0 && c < n) {
            if (m[r][c] <= target) {
                count += r + 1; // whole column segment qualifies
                c++;
            } else {
                r--;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] m = {{1,5,9},{10,11,13},{12,13,15}};
        System.out.println(kthSmallest(m, 8)); // 13
    }
}
