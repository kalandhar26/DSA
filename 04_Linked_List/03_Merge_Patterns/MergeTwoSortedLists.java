// Problem: Merge Two Sorted Lists (LeetCode 21)
// Link: https://leetcode.com/problems/merge-two-sorted-lists/
// Idea: Dummy head + tail pointer; at each step append the smaller of the
// two current nodes. O(n+m), O(1).

public class MergeTwoSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = l1 != null ? l1 : l2;
        return dummy.next;
    }

    static ListNode build(int[] vals) {
        if (vals.length == 0) return null;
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
        print(mergeTwoLists(build(new int[]{1, 2, 4}), build(new int[]{1, 3, 4})));
        // 1 1 2 3 4 4
    }
}
