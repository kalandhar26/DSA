// Problem: Reverse Vowels of a String (LeetCode 345)
// Link: https://leetcode.com/problems/reverse-vowels-of-a-string/
// Idea: Two pointers — left finds next vowel, right finds previous vowel,
// swap them. Consonants stay put. O(n).

public class ReverseVowelsOfString {

    public static String reverseVowels(String s) {
        char[] chars = s.toCharArray();
        int left = 0, right = chars.length - 1;
        while (left < right) {
            while (left < right && !isVowel(chars[left])) left++;
            while (left < right && !isVowel(chars[right])) right--;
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

    static boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) >= 0;
    }

    public static void main(String[] args) {
        System.out.println(reverseVowels("hello"));     // holle
        System.out.println(reverseVowels("aEIOU"));     // UOIEA
        System.out.println(reverseVowels("DesignGUY")); // "DUsignGeY"
    }
}
