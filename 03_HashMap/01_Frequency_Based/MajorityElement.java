// Problem: Majority Element (LeetCode 169)
// Link: https://leetcode.com/problems/majority-element/
// Idea: Boyer-Moore voting — the majority element outvotes all others
// combined. Cancel pairs of differing values; survivor is the answer.
// O(n) time, O(1) space (hashmap alternative is O(n) space).

public class MajorityElement {

    public static int majorityElement(int[] nums) {
        int candidate = 0, votes = 0;
        for (int x : nums) {
            if (votes == 0) candidate = x;
            votes += (x == candidate) ? 1 : -1;
        }
        return candidate;
    }

    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{3, 2, 3}));        // 3
        System.out.println(majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2})); // 2
    }
}
