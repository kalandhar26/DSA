// Problem: Partition List (LeetCode 86)
// Link: https://leetcode.com/problems/partition-list/
// Idea: Two chains — one for values < x, one for >= x — then join them.
// Preserves relative order within each partition. O(n), O(1).

public class PartitionList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode partition(ListNode head, int x) {
        ListNode before = new ListNode(0), after = new ListNode(0);
        ListNode bTail = before, aTail = after;
        while (head != null) {
            if (head.val < x) {
                bTail.next = head;
                bTail = head;
            } else {
                aTail.next = head;
                aTail = head;
            }
            head = head.next;
        }
        bTail.next = after.next;
        aTail.next = null;
        return before.next;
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
        print(partition(build(new int[]{1, 4, 3, 2, 5, 2}), 3)); // 1 2 2 4 3 5
    }
}
