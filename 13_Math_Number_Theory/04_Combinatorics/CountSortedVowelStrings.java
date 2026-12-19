// Problem: Count Sorted Vowel Strings (LeetCode 1641)
// Link: https://leetcode.com/problems/count-sorted-vowel-strings/
// Idea: Strings of length n over vowels aeiou in non-decreasing order =
// combinations with repetition = C(n+4, 4). Computed iteratively. O(n).

public class CountSortedVowelStrings {

    public static int countVowelStrings(int n) {
        // C(n+4,4) = (n+4)(n+3)(n+2)(n+1)/24
        long res = 1;
        for (int i = 1; i <= 4; i++) {
            res = res * (n + i) / i;
        }
        return (int) res;
    }

    public static void main(String[] args) {
        System.out.println(countVowelStrings(1)); // 5
        System.out.println(countVowelStrings(2)); // 15
    }
}
