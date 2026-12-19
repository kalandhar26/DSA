// Problem: Gas Station (LeetCode 134)
// Link: https://leetcode.com/problems/gas-station/
// Idea: If total gas < total cost, impossible. Otherwise exactly one valid
// start exists. Track running balance; when balance goes negative at station
// i, the start must be AFTER i (reset start=i+1, balance=0). O(n).

public class GasStation {

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0, balance = 0, start = 0;
        for (int i = 0; i < gas.length; i++) {
            total += gas[i] - cost[i];
            balance += gas[i] - cost[i];
            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }
        return total < 0 ? -1 : start;
    }

    public static void main(String[] args) {
        System.out.println(canCompleteCircuit(new int[]{1,2,3,4,5}, new int[]{3,4,5,1,2})); // 3
        System.out.println(canCompleteCircuit(new int[]{2,3,4}, new int[]{3,4,3}));          // -1
    }
}
