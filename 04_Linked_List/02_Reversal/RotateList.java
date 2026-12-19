// Problem: Rotate List (LeetCode 61)
// Link: https://leetcode.com/problems/rotate-list/
// Idea: k mod n effective rotations. Close the list into a circle, then
// break it k positions from the end — the new head is the k-th node from
// the tail. O(n).

public class RotateList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }
        k %= n;
        if (k == 0) return head;
        tail.next = head; // make circle
        ListNode newTail = head;
        for (int i = 0; i < n - k; i++) newTail = newTail.next;
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    static ListNode build(int[] vals) {
        ListNode head = new ListNode(vals[0]), cur = head;
        for (int i = 1; i < vals.length; i++) {
            cur.next = new ListNode(vals[i]);
            cur = cur.next;
        }
        return head;
    }

    static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        print(rotateRight(build(new int[]{1, 2, 3, 4, 5}), 2)); // 4 5 1 2 3
        print(rotateRight(build(new int[]{0, 1, 2}), 4));       // 2 0 1
    }
}
