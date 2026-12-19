// Problem: Remove Duplicates from Sorted List (LeetCode 83)
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-list/
// Idea: Sorted list — skip nodes equal to their predecessor. Keep a `prev`
// pointer; advance cur while cur.val == prev.val. O(n), O(1).

public class RemoveDuplicatesFromSortedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode prev = head, cur = head.next;
        while (cur != null) {
            if (cur.val == prev.val) {
                prev.next = cur.next;
            } else {
                prev = cur;
            }
            cur = cur.next;
        }
        return head;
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
        print(deleteDuplicates(build(new int[]{1, 1, 2, 3, 3}))); // 1 2 3
    }
}
