// Problem: Reverse Linked List II (LeetCode 92)
// Link: https://leetcode.com/problems/reverse-linked-list-ii/
// Idea: Move a pointer to node `left-1`, then reverse the next `right-left+1`
// nodes iteratively, reattaching the tail. O(n), O(1).

public class ReverseLinkedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < left - 1; i++) prev = prev.next;
        ListNode start = prev.next;      // first node of segment
        ListNode then = start;
        ListNode tail = null;
        for (int i = 0; i < right - left + 1; i++) {
            ListNode nxt = then.next;
            then.next = tail;
            tail = then;
            then = nxt;
        }
        prev.next = tail;
        start.next = then;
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
        print(reverseBetween(build(new int[]{1, 2, 3, 4, 5}), 2, 4)); // 1 4 3 2 5
        print(reverseBetween(build(new int[]{5}), 1, 1));             // 5
    }
}
