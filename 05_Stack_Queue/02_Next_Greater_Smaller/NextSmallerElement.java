// Problem: Next Smaller Element (InterviewBit — nearest smaller to left)
// Link: https://www.interviewbit.com/problems/nearest-smaller-element/
// Idea: For each element find the nearest element to its LEFT that is
// smaller. Monotonic increasing stack: pop larger/equal elements, the new
// top (if any) is the answer. O(n).

import java.util.*;

public class NextSmallerElement {

    public static int[] prevSmaller(int[] A) {
        int n = A.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // increasing values
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && stack.peek() >= A[i]) stack.pop();
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(A[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] res = prevSmaller(new int[]{4, 5, 2, 10, 8, 12, 7});
        for (int x : res) System.out.print(x + " ");
        System.out.println(); // -1 4 -1 2 2 8 2
    }
}
