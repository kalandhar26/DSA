// Problem: Palindrome Linked List (LeetCode 234)
// Link: https://leetcode.com/problems/palindrome-linked-list/
// Idea: Fast/slow finds middle; reverse the second half; compare node by
// node; (optionally restore). O(n), O(1).

public class PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static boolean isPalindrome(ListNode head) {
        // find middle
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        // reverse second half starting at slow
        ListNode prev = null, cur = slow;
        while (cur != null) {
            ListNode nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        // compare first half with reversed second half
        ListNode left = head, right = prev;
        while (right != null) {
            if (left.val != right.val) return false;
            left = left.next;
            right = right.next;
        }
        return true;
    }

    static ListNode build(int[] vals) {
        ListNode head = new ListNode(vals[0]), cur = head;
        for (int i = 1; i < vals.length; i++) {
            cur.next = new ListNode(vals[i]);
            cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome(build(new int[]{1, 2, 3, 2, 1}))); // true
        System.out.println(isPalindrome(build(new int[]{1, 2, 3})));       // false
    }
}
