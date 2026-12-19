// Problem: Linked List Cycle II (LeetCode 142)
// Link: https://leetcode.com/problems/linked-list-cycle-ii/
// Idea: Phase 1 — fast/slow meet inside the cycle. Phase 2 — reset slow to
// head, move both 1 step; they meet at the cycle ENTRY. Proof: distance
// head->entry equals meeting->entry. O(n), O(1).

public class LinkedListCycleII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) break;
        }
        if (fast == null || fast.next == null) return null;
        slow = head;
        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        ListNode a = new ListNode(1), b = new ListNode(2),
                 c = new ListNode(3), d = new ListNode(4);
        a.next = b; b.next = c; c.next = d; d.next = b; // entry = b(2)
        System.out.println(detectCycle(a).val); // 2
    }
}
