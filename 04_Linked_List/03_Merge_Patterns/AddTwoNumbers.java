// Problem: Add Two Numbers (LeetCode 2)
// Link: https://leetcode.com/problems/add-two-numbers/
// Idea: Digits are stored least-significant-first — just add with carry
// walking both lists simultaneously, building the result. O(max(m,n)).

public class AddTwoNumbers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry > 0) {
            int sum = carry;
            if (l1 != null) { sum += l1.val; l1 = l1.next; }
            if (l2 != null) { sum += l2.val; l2 = l2.next; }
            tail.next = new ListNode(sum % 10);
            carry = sum / 10;
            tail = tail.next;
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
        print(addTwoNumbers(build(new int[]{2, 4, 3}), build(new int[]{5, 6, 4})));
        // 7 0 8  (342 + 465 = 807)
    }
}
