// Problem: Restore IP Addresses (LeetCode 93)
// Link: https://leetcode.com/problems/restore-ip-addresses/
// Idea: Backtracking — place 3 dots splitting s into 4 valid octets (0-255,
// no leading zeros unless "0"). Prune invalid segments early. O(3^4 * len).

import java.util.*;

public class RestoreIPAddresses {

    public static List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        backtrack(s, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(String s, int start, List<String> parts,
                                  List<String> res) {
        if (parts.size() == 4) {
            if (start == s.length()) res.add(String.join(".", parts));
            return;
        }
        int remaining = 4 - parts.size();
        // each remaining part needs >=1 char + dots between
        for (int len = 1; len <= 3 && start + len <= s.length(); len++) {
            String part = s.substring(start, start + len);
            if (!isValidOctet(part)) continue;
            // prune: not enough chars left for remaining parts
            if (s.length() - (start + len) < remaining - 1) break;
            parts.add(part);
            backtrack(s, start + len + 1, parts, res);
            parts.remove(parts.size() - 1);
        }
    }

    private static boolean isValidOctet(String p) {
        if (p.length() > 1 && p.charAt(0) == '0') return false;
        int val = 0;
        for (char c : p.toCharArray()) {
            if (!Character.isDigit(c)) return false;
            val = val * 10 + (c - '0');
        }
        return val <= 255;
    }

    public static void main(String[] args) {
        System.out.println(restoreIpAddresses("25525511135"));
        // [255.255.11.135, 255.255.111.35]
        System.out.println(restoreIpAddresses("0000")); // [0.0.0.0]
    }
}
