// Problem: Boats to Save People (LeetCode 881)
// Link: https://leetcode.com/problems/boats-to-save-people/
// Idea: Sort people by weight. Greedy two pointers: pair the heaviest with
// the lightest remaining; if they fit together (<= limit) take both, else the
// heavy one goes alone. O(n log n) time.

import java.util.Arrays;

public class BoatsToSavePeople {

    public static int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int boats = 0, left = 0, right = people.length - 1;
        while (left <= right) {
            if (people[left] + people[right] <= limit) {
                left++; // lightest also fits -> both board
            }
            right--;    // heaviest boards either way
            boats++;
        }
        return boats;
    }

    public static void main(String[] args) {
        System.out.println(numRescueBoats(new int[]{3, 2, 2, 1}, 3)); // 3
    }
}
