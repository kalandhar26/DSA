// Problem: Reorder List (LeetCode 143)
// Link: https://leetcode.com/problems/reorder-list/
// Idea: 1) Find middle (slow/fast). 2) Reverse second half. 3) Interleave
// first half with reversed second half. O(n) time, O(1) space.

public class ReorderList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static void reorderList(ListNode head) {
        if (head == null || head.next == null) return;
        // find middle
        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = slow.next;
        slow.next = null;
        // reverse second half
        ListNode prev = null, cur = second;
        while (cur != null) {
            ListNode nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        // merge
        ListNode first = head;
        while (prev != null) {
            ListNode t1 = first.next, t2 = prev.next;
            first.next = prev;
            prev.next = t1;
            first = t1;
            prev = t2;
        }
    }

    private static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        reorderList(head);
        print(head); // 1 5 2 4 3
    }
}
