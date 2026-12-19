// Problem: Counting Bits (popcount range version)
// Link: https://leetcode.com/problems/counting-bits/ (variant)
// Idea: Count total set bits in all numbers from 0 to n. Block decomposition:
// full blocks of size 2^k contribute k*2^(k-1) bits; recurse on remainder.
// O(log n).

public class CountingBits {

    public static int countTotalSetBits(int n) {
        if (n == 0) return 0;
        // find largest power of 2 <= n
        int p = 1;
        while ((p << 1) <= n) p <<= 1;
        int bitsInP = log2(p);
        // bits in [0, p-1] = bitsInP * p/2
        int total = bitsInP * (p / 2);
        // plus bits in [p, n] = (n - p + 1) ones in MSB + countTotalSetBits(n - p)
        return total + (n - p + 1) + countTotalSetBits(n - p);
    }

    private static int log2(int x) {
        return 31 - Integer.numberOfLeadingZeros(x);
    }

    public static void main(String[] args) {
        System.out.println(countTotalSetBits(5));  // 7 ([0,1,10,11,100,101,110 -> bits 0+1+1+2+1+2+2=... let code verify])
        System.out.println(countTotalSetBits(3));  // 4
    }
}
