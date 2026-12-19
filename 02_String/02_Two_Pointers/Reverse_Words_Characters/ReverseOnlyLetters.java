// Problem: Reverse Only Letters (LeetCode 917)
// Link: https://leetcode.com/problems/reverse-only-letters/
// Idea: Two pointers swapping only alphabetic characters; digits, spaces,
// punctuation stay in place. O(n).

public class ReverseOnlyLetters {

    public static String reverseOnlyLetters(String s) {
        char[] chars = s.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            while (left < right && !Character.isLetter(chars[left])) left++;
            while (left < right && !Character.isLetter(chars[right])) right--;
            if (left < right) {
                char tmp = chars[left];
                chars[left] = chars[right];
                chars[right] = tmp;
                left++;
                right--;
            }
        }
        return new String(chars);
    }

    public static void main(String[] args) {
        System.out.println(reverseOnlyLetters("ab-cd"));     // dc-ba
        System.out.println(reverseOnlyLetters("a-bC-dEf-ghIj")); // j-Ih-gfE-dCba
    }
}
