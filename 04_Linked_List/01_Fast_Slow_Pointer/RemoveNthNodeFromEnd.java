// Problem: Remove Nth Node From End of List (LeetCode 19)
// Link: https://leetcode.com/problems/remove-nth-node-from-end-of-list/
// Idea: Fast pointer goes n steps ahead; then both move together. When fast
// hits null, slow sits at the node BEFORE the target — remove it.
// O(n), O(1).

public class RemoveNthNodeFromEnd {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) fast = fast.next;
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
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
        print(removeNthFromEnd(build(new int[]{1, 2, 3, 4, 5}), 2)); // 1 2 3 5
        print(removeNthFromEnd(build(new int[]{1}), 1));            // (empty)
    }
}
