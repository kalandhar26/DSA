// Problem: Brick Wall (LeetCode 554)
// Link: https://leetcode.com/problems/brick-wall/
// Idea: A vertical line not crossing bricks = a gap position shared by all
// rows. For each row compute cumulative widths (gap positions); count how
// many rows have each gap; answer = rows - max overlap. O(total bricks).

import java.util.*;

public class BrickWall {

    public static int leastBricks(List<List<Integer>> wall) {
        Map<Long, Integer> gapCount = new HashMap<>();
        for (List<Integer> row : wall) {
            long pos = 0;
            // skip last brick — its right edge is the wall boundary, not a gap
            for (int i = 0; i < row.size() - 1; i++) {
                pos += row.get(i);
                gapCount.merge(pos, 1, Integer::sum);
            }
        }
        int maxOverlap = 0;
        for (int c : gapCount.values()) maxOverlap = Math.max(maxOverlap, c);
        return wall.size() - maxOverlap;
    }

    public static void main(String[] args) {
        List<List<Integer>> wall = Arrays.asList(
            Arrays.asList(1, 2, 2, 1),
            Arrays.asList(3, 1, 2),
            Arrays.asList(1, 3, 2),
            Arrays.asList(2, 4),
            Arrays.asList(3, 1, 2),
            Arrays.asList(1, 3, 1, 1));
        System.out.println(leastBricks(wall)); // 2
    }
}
