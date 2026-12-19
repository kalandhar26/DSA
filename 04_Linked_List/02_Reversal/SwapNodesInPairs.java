// Problem: Swap Nodes in Pairs (LeetCode 24)
// Link: https://leetcode.com/problems/swap-nodes-in-pairs/
// Idea: Recursively/iteratively swap each adjacent pair. With dummy node:
// prev -> a -> b becomes prev -> b -> a. Handle odd tail. O(n).

public class SwapNodesInPairs {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = first.next;
            prev.next = second;
            first.next = second.next;
            second.next = first;
            prev = first;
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
        print(swapPairs(build(new int[]{1, 2, 3, 4}))); // 2 1 4 3
        print(swapPairs(build(new int[]{1, 2, 3})));   // 2 1 3
    }
}
