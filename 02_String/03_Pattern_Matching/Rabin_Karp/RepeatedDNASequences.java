// Problem: Repeated DNA Sequences (LeetCode 187)
// Link: https://leetcode.com/problems/repeated-dna-sequences/
// Idea: Rolling hash over length-10 windows. Encode ACGT as 2 bits each ->
// a 20-bit integer; slide the window updating the hash in O(1). Report
// substrings whose hash was already seen (dedupe via a reported set).
// O(n).

import java.util.*;

public class RepeatedDNASequences {

    public static List<String> findRepeatedDnaSequences(String s) {
        List<String> res = new ArrayList<>();
        if (s.length() < 10) return res;
        Set<Integer> seen = new HashSet<>(), reported = new HashSet<>();
        int mask = (1 << 20) - 1;
        int hash = 0;
        for (int i = 0; i < s.length(); i++) {
            hash = ((hash << 2) | encode(s.charAt(i))) & mask;
            if (i >= 9) {
                String sub = s.substring(i - 9, i + 1);
                if (!seen.add(hash) && reported.add(hash)) res.add(sub);
            }
        }
        return res;
    }

    static int encode(char c) {
        switch (c) {
            case 'A': return 0;
            case 'C': return 1;
            case 'G': return 2;
            default:  return 3; // T
        }
    }

    public static void main(String[] args) {
        System.out.println(findRepeatedDnaSequences(
            "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTTGGGCCA"));
        // [AAAAA, CCCCC]
    }
}
