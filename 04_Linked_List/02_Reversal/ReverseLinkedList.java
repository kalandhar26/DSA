// Problem: Reverse Linked List (LeetCode 206)
// Link: https://leetcode.com/problems/reverse-linked-list/
// Idea: Iterative — keep prev/cur/next; flip each next pointer. Or recursive:
// reverse the tail, then point head.next to it. O(n).

public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        return prev;
    }

    // Recursive version
    public static ListNode reverseListRec(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode newHead = reverseListRec(head.next);
        head.next.next = head;
        head.next = null;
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
        print(reverseList(build(new int[]{1, 2, 3, 4, 5}))); // 5 4 3 2 1
        print(reverseListRec(build(new int[]{1, 2})));        // 2 1
    }
}
