// Problem: Remove Duplicates from Sorted List II (LeetCode 82)
// Link: https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/
// Idea: Remove ALL nodes that have duplicates. Walk with prev; when a run of
// equal values is found, unlink the whole run. Dummy head handles head dups.
// O(n), O(1).

public class RemoveDuplicatesFromSortedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null) {
            ListNode cur = prev.next;
            if (cur.next != null && cur.next.val == cur.val) {
                // skip entire run of cur.val
                while (cur != null && cur.val == prev.next.val) {
                    cur = cur.next;
                }
                prev.next = cur;
            } else {
                prev = prev.next;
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
        print(deleteDuplicates(build(new int[]{1, 2, 3, 3, 4, 4, 5}))); // 1 2 5
        print(deleteDuplicates(build(new int[]{1, 1, 1, 2, 3})));       // 2 3
    }
}
