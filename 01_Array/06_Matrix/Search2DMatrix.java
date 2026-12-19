// Problem: Search a 2D Matrix (LeetCode 74)
// Link: https://leetcode.com/problems/search-a-2d-matrix/
// Idea: Matrix is sorted row-wise AND each row starts after previous row's
// end — treat it as one sorted array of m*n and binary search on the flat
// index. idx -> (idx / n, idx % n). O(log(mn)).

public class Search2DMatrix {

    public static boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int lo = 0, hi = m * n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int val = matrix[mid / n][mid % n];
            if (val == target) return true;
            if (val < target) lo = mid + 1;
            else hi = mid - 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        System.out.println(searchMatrix(mat, 3));  // true
        System.out.println(searchMatrix(mat, 13)); // false
    }
}
