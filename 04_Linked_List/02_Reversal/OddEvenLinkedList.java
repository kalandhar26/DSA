// Problem: Odd Even Linked List (LeetCode 328)
// Link: https://leetcode.com/problems/odd-even-linked-list/
// Idea: Split into two chains — odd-indexed and even-indexed nodes — then
// append even chain after odd. O(n), O(1).

public class OddEvenLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode oddEvenList(ListNode head) {
        if (head == null) return null;
        ListNode odd = head, even = head.next, evenHead = even;
        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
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
        print(oddEvenList(build(new int[]{1, 2, 3, 4, 5}))); // 1 3 5 2 4
        print(oddEvenList(build(new int[]{2, 1, 3, 5, 6, 4, 7}))); // 2 3 6 7 1 5 4
    }
}
