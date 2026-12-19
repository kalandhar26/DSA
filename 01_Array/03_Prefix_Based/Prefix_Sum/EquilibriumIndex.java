// Problem: Equilibrium Index of an Array (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/equilibrium-point-1587115620/1
// Idea: Same idea as Find Pivot Index — index where sum of elements before
// equals sum of elements after. O(n) with total-sum trick, O(1) space.

public class EquilibriumIndex {

    public static int equilibriumPoint(int[] arr) {
        int total = 0;
        for (int x : arr) total += x;
        int left = 0;
        for (int i = 0; i < arr.length; i++) {
            if (left == total - left - arr[i]) return i;
            left += arr[i];
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(equilibriumPoint(new int[]{1, 3, 5, 2, 6})); // 2
        System.out.println(equilibriumPoint(new int[]{1, 2, 3}));       // -1
    }
}
