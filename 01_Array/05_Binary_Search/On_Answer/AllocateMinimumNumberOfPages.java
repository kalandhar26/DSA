// Problem: Allocate Minimum Number of Pages (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/allocate-minimum-number-of-pages0937/1
// Idea: Same pattern as Capacity To Ship Packages — binary search on the
// max pages any student gets. For limit L, greedily fill students; feasible
// if students needed <= m. Minimize L. O(n log total).

public class AllocateMinimumNumberOfPages {

    public static int allocate(int[] books, int m) {
        int lo = 0, hi = 0;
        for (int b : books) {
            lo = Math.max(lo, b);
            hi += b;
        }
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (studentsNeeded(books, mid) <= m) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    static int studentsNeeded(int[] books, int limit) {
        int students = 1, pages = 0;
        for (int b : books) {
            if (pages + b > limit) {
                students++;
                pages = 0;
            }
            pages += b;
        }
        return students;
    }

    public static void main(String[] args) {
        System.out.println(allocate(new int[]{12, 34, 67, 90}, 2)); // 113
    }
}
