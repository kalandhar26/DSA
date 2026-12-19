// Problem: Pascal's Triangle II (LeetCode 119)
// Link: https://leetcode.com/problems/pascals-triangle-ii/
// Idea: Return only row `rowIndex`. Build iteratively with 1s at ends.
// O(rowIndex).

import java.util.*;

public class PascalsTriangleII {

    public static List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        for (int i = 0; i <= rowIndex; i++) {
            row.add(1);
            for (int j = i - 1; j > 0; j--) {
                row.set(j, row.get(j) + row.get(j - 1));
            }
        }
        return row;
    }

    public static void main(String[] args) {
        System.out.println(getRow(3)); // [1, 3, 3, 1]
        System.out.println(getRow(0)); // [1]
    }
}
