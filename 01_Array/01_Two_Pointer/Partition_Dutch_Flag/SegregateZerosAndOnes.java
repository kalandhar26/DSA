// Problem: Segregate 0s and 1s (GeeksforGeeks)
// Link: https://www.geeksforgeeks.org/problems/segregate-0s-and-1s5106/1
// Idea: Classic Dutch National Flag with two classes. `left` collects 0s from
// the front, `right` collects 1s from the back. O(n), O(1).

public class SegregateZerosAndOnes {

    public static void segregate01(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            while (left < right && arr[left] == 0) left++;
            while (left < right && arr[right] == 1) right--;
            if (left < right) {
                int tmp = arr[left];
                arr[left] = arr[right];
                arr[right] = tmp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 1, 1, 0, 1, 0};
        segregate01(arr);
        for (int x : arr) System.out.print(x + " ");
        System.out.println(); // 0 0 0 0 1 1 1 1
    }
}
