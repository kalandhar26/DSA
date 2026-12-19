// Problem: Reverse String (LeetCode 344)
// Link: https://leetcode.com/problems/reverse-string/
// Idea: Place one pointer at each end and swap characters, moving inward
// until the pointers meet. O(n) time, O(1) extra space.

public class ReverseString {

    public static void reverse(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char tmp = s[left];
            s[left] = s[right];
            s[right] = tmp;
            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        char[] s = "hello".toCharArray();
        reverse(s);
        System.out.println(new String(s)); // olleh
    }
}
