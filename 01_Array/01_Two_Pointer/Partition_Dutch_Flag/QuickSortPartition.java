// Problem: Quicksort Partition (Coding Ninjas)
// Link: https://www.codingninjas.com/studio/problems/quick-sort_983625
// Idea: Lomuto partition — pick last element as pivot, `i` marks the boundary
// of the "less than pivot" region. Everything <= pivot swaps forward.
// Returns the final pivot index. O(n) per partition.

public class QuickSortPartition {

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
            }
        }
        int tmp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = tmp;
        return i + 1;
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 4, 2, 7, 1, 6};
        int p = partition(arr, 0, arr.length - 1);
        System.out.println("pivot index: " + p); // pivot 6 lands at index 5
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}
