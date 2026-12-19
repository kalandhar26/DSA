// Problem: Counting Inversions (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/counting-inversions-using-set-in-c-stl/
// Idea: An inversion is a pair i<j with a[i]>a[j]. Naive check is O(n^2).
// Efficient: merge sort counts inversions while merging — whenever the right
// element is taken first, all remaining left elements form inversions.
// O(n log n) time.

public class CountingInversions {

    static long count;
    static int[] temp;

    static void mergeSort(int[] a, int lo, int hi) {
        if (hi - lo <= 1) return;
        int mid = (lo + hi) / 2;
        mergeSort(a, lo, mid);
        mergeSort(a, mid, hi);
        int i = lo, j = mid, k = lo;
        while (i < mid && j < hi) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                count += mid - i; // all of a[i..mid) are > a[j]
                temp[k++] = a[j++];
            }
        }
        while (i < mid) temp[k++] = a[i++];
        while (j < hi) temp[k++] = a[j++];
        System.arraycopy(temp, lo, a, lo, hi - lo);
    }

    public static long countInversions(int[] nums) {
        count = 0;
        temp = new int[nums.length];
        mergeSort(nums, 0, nums.length);
        return count;
    }

    public static void main(String[] args) {
        // inversions: (8,3)(8,6)(8,4)(8,5)(8,1)(7,3)... compute on example
        System.out.println(countInversions(new int[]{2, 4, 1, 3, 5})); // 3
    }
}
