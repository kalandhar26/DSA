// Problem: Pascal's Triangle (LeetCode 118)
// Link: https://leetcode.com/problems/pascals-triangle/
// Idea: Each row built from previous: C(n,k) = C(n-1,k-1) + C(n-1,k).
// O(n^2).

import java.util.*;

public class PascalsTriangle {

    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) row.add(1);
                else row.add(triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j));
            }
            triangle.add(row);
        }
        return triangle;
    }

    public static void main(String[] args) {
        for (List<Integer> row : generate(5)) System.out.println(row);
        // [1], [1,1], [1,2,1], [1,3,3,1], [1,4,6,4,1]
    }
}
