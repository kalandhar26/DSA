// Problem: Three Way Partitioning (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/three-way-partitioning/1
// Idea: Partition around a pivot value into < pivot | == pivot | > pivot
// using `lt`, `i`, `gt` pointers (Dutch National Flag generalized).
// O(n), O(1).

public class ThreeWayPartitioning {

    public static void threeWayPartition(int[] arr, int low, int high, int pivot) {
        int lt = low, i = low, gt = high;
        while (i <= gt) {
            if (arr[i] < pivot) {
                swap(arr, lt++, i++);
            } else if (arr[i] > pivot) {
                swap(arr, i, gt--);
            } else {
                i++;
            }
        }
    }

    static void swap(int[] a, int i, int j) {
        int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 8, 3, 7, 9, 3};
        threeWayPartition(arr, 0, arr.length - 1, 5);
        for (int x : arr) System.out.print(x + " ");
        System.out.println(); // <5 ... ==5 ... >5  e.g. 3 1 3 3 5 8 7 9
    }
}
