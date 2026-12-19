// Problem: Add Two Numbers II (LeetCode 445)
// Link: https://leetcode.com/problems/add-two-numbers-ii/
// Idea: Digits are MOST-significant-first here — reverse both lists, add
// like Add Two Numbers, reverse the result back. O(m+n).

public class AddTwoNumbersII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode r1 = reverse(l1), r2 = reverse(l2);
        ListNode dummy = new ListNode(0), tail = dummy;
        int carry = 0;
        while (r1 != null || r2 != null || carry > 0) {
            int sum = carry;
            if (r1 != null) { sum += r1.val; r1 = r1.next; }
            if (r2 != null) { sum += r2.val; r2 = r2.next; }
            tail.next = new ListNode(sum % 10);
            carry = sum / 10;
            tail = tail.next;
        }
        return reverse(dummy.next);
    }

    static ListNode reverse(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        return prev;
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
        print(addTwoNumbers(build(new int[]{7, 2, 4, 3}), build(new int[]{5, 6, 4})));
        // 7 8 0 7  (7243 + 564 = 7807)
    }
}
