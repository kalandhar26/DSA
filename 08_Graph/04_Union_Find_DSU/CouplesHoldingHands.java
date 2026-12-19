// Problem: Couples Holding Hands (LeetCode 765)
// Link: https://leetcode.com/problems/couples-holding-hands/
// Idea: Couple i sits at positions 2i, 2i+1. Greedy: for each couple,
// ensure positions 2i/2i+1 hold partners — swap with wherever the partner
// currently sits. Union-Find alternative: model positions; answer = swaps.
// Greedy O(n).

public class CouplesHoldingHands {

    public static int minSwapsCouples(int[] row) {
        int n = row.length;
        // partner[x] = the person who belongs with x (x^1 since couples are 0-1,2-3,...)
        // positionOf[person] = seat index
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) pos[row[i]] = i;
        int swaps = 0;
        for (int i = 0; i < n; i += 2) {
            int first = row[i];
            int partner = first ^ 1; // couples are consecutive numbers
            if (row[i + 1] == partner) continue;
            // find partner's seat and swap into i+1
            int pSeat = pos[partner];
            int other = row[pSeat];
            // swap row[i+1] and row[pSeat]
            row[i + 1] = partner;
            row[pSeat] = other;
            pos[partner] = i + 1;
            pos[other] = pSeat;
            swaps++;
        }
        return swaps;
    }

    public static void main(String[] args) {
        System.out.println(minSwapsCouples(new int[]{0,2,1,3})); // 1
        System.out.println(minSwapsCouples(new int[]{3,2,0,1})); // 0
    }
}
