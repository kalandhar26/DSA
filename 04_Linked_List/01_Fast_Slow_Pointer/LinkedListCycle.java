// Problem: Linked List Cycle (LeetCode 141)
// Link: https://leetcode.com/problems/linked-list-cycle/
// Idea: Floyd's tortoise & hare — slow moves 1 step, fast moves 2. If they
// meet, there's a cycle; if fast hits null, no cycle. O(n), O(1).

public class LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        ListNode a = new ListNode(1), b = new ListNode(2),
                 c = new ListNode(3), d = new ListNode(4);
        a.next = b; b.next = c; c.next = d; d.next = b; // cycle at b
        System.out.println(hasCycle(a)); // true
        d.next = null;
        System.out.println(hasCycle(a)); // false
    }
}
