// Problem: Reverse String (basic — char array version, LeetCode 344)
// Link: https://leetcode.com/problems/reverse-string/
// Idea: Swap characters from both ends moving inward. O(n), O(1).
// (String-level variant shown here too.)

public class ReverseString {

    public static void reverseString(char[] s) {
        int left = 0, right = s.length - 1;
        while (left < right) {
            char tmp = s[left];
            s[left] = s[right];
            s[right] = tmp;
            left++;
            right--;
        }
    }

    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        char[] c = "hello".toCharArray();
        reverseString(c);
        System.out.println(new String(c)); // olleh
        System.out.println(reverse("world")); // dlrow
    }
}
