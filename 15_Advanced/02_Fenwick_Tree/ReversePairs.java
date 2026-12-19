// Problem: Reverse Pairs (LeetCode 493)
// Link: https://leetcode.com/problems/reverse-pairs/
// Idea: Merge-sort variant — count pairs (i<j) with nums[i] > 2*nums[j].
// During merge, for each left element count right elements satisfying
// nums[i] > 2*nums[j] using two pointers. O(n log n).

public class ReversePairs {

    public static int reversePairs(int[] nums) {
        return mergeSort(nums, 0, nums.length - 1);
    }

    private static int mergeSort(int[] nums, int lo, int hi) {
        if (lo >= hi) return 0;
        int mid = (lo + hi) / 2;
        int count = mergeSort(nums, lo, mid) + mergeSort(nums, mid + 1, hi);
        // count cross pairs: i in [lo,mid], j in [mid+1,hi], nums[i] > 2*nums[j]
        int j = mid + 1;
        for (int i = lo; i <= mid; i++) {
            while (j <= hi && (long) nums[i] > 2L * nums[j]) j++;
            count += j - (mid + 1);
        }
        // merge
        int[] tmp = new int[hi - lo + 1];
        int a = lo, b = mid + 1, k = 0;
        while (a <= mid && b <= hi) {
            if (nums[a] <= nums[b]) tmp[k++] = nums[a++];
            else tmp[k++] = nums[b++];
        }
        while (a <= mid) tmp[k++] = nums[a++];
        while (b <= hi) tmp[k++] = nums[b++];
        System.arraycopy(tmp, 0, nums, lo, tmp.length);
        return count;
    }

    public static void main(String[] args) {
        System.out.println(reversePairs(new int[]{1,3,2,3,1})); // 2
        System.out.println(reversePairs(new int[]{2,4,3,5,1})); // 3
    }
}
