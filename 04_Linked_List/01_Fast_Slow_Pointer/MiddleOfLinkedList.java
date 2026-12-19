// Problem: Middle of the Linked List (LeetCode 876)
// Link: https://leetcode.com/problems/middle-of-the-linked-list/
// Idea: Fast pointer moves 2 steps, slow moves 1. When fast reaches the end,
// slow sits at the middle. For even length, return the SECOND middle.
// O(n), O(1).

public class MiddleOfLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    static ListNode build(int[] vals) {
        ListNode head = new ListNode(vals[0]), cur = head;
        for (int i = 1; i < vals.length; i++) {
            cur.next = new ListNode(vals[i]);
            cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(middleNode(build(new int[]{1, 2, 3, 4, 5})).val); // 3
        System.out.println(middleNode(build(new int[]{1, 2, 3, 4})).val);    // 3 (second middle)
    }
}
