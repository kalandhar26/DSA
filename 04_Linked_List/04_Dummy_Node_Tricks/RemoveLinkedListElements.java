// Problem: Remove Linked List Elements (LeetCode 203)
// Link: https://leetcode.com/problems/remove-linked-list-elements/
// Idea: Dummy head so removing the first node is uniform. Walk with prev;
// unlink any node whose val == val. O(n), O(1).

public class RemoveLinkedListElements {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode cur = dummy;
        while (cur.next != null) {
            if (cur.next.val == val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return dummy.next;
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
        print(removeElements(build(new int[]{1, 2, 6, 3, 4, 5, 6}), 6)); // 1 2 3 4 5
    }
}
