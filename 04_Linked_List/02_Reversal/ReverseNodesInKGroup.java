// Problem: Reverse Nodes in k-Group (LeetCode 25)
// Link: https://leetcode.com/problems/reverse-nodes-in-k-group/
// Idea: For each block of k nodes, reverse it; if a partial block remains,
// leave it as is. Uses a helper reverseK + tracking the node after the
// block. O(n).

public class ReverseNodesInKGroup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;
        while (true) {
            // check if k nodes exist after groupPrev
            ListNode kth = groupPrev;
            for (int i = 0; i < k; i++) {
                kth = kth.next;
                if (kth == null) return dummy.next;
            }
            ListNode groupNext = kth.next;
            ListNode start = groupPrev.next; // tail of the reversed segment
            // reverse nodes groupPrev.next .. kth
            ListNode prev = groupNext, cur = start;
            while (cur != groupNext) {
                ListNode nxt = cur.next;
                cur.next = prev;
                prev = cur;
                cur = nxt;
            }
            groupPrev.next = prev; // prev is now the segment's new head
            groupPrev = start;     // `start` is now the segment's tail
        }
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
        print(reverseKGroup(build(new int[]{1, 2, 3, 4, 5}), 2)); // 2 1 4 3 5
        print(reverseKGroup(build(new int[]{1, 2, 3, 4, 5}), 3)); // 3 2 1 4 5
    }
}
