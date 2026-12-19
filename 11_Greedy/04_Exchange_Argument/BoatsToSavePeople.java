// Problem: Boats to Save People (LeetCode 881)
// Link: https://leetcode.com/problems/boats-to-save-people/
// Idea: Each boat holds <=2 people, capacity limit. Sort weights; pair
// heaviest with lightest if they fit, else heaviest alone. O(n log n).

import java.util.*;

public class BoatsToSavePeople {

    public static int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int boats = 0, left = 0, right = people.length - 1;
        while (left <= right) {
            if (people[left] + people[right] <= limit) {
                left++; // pair lightest with heaviest
            }
            right--;
            boats++;
        }
        return boats;
    }

    public static void main(String[] args) {
        System.out.println(numRescueBoats(new int[]{1,2}, 3));       // 1
        System.out.println(numRescueBoats(new int[]{3,2,2,1}, 3));   // 3
        System.out.println(numRescueBoats(new int[]{3,5,3,5}, 5));   // 4
    }
}
