// Problem: Intersection of Two Linked Lists (LeetCode 160)
// Link: https://leetcode.com/problems/intersection-of-two-linked-lists/
// Idea: Two pointers walk both lists; when one hits null it restarts at the
// OTHER list's head. They meet at the intersection (or both null). O(n+m).

public class IntersectionOfTwoLinkedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode a = headA, b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a;
    }

    public static void main(String[] args) {
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);
        ListNode a = new ListNode(4);
        a.next = new ListNode(1);
        a.next.next = common;
        ListNode b = new ListNode(5);
        b.next = new ListNode(6);
        b.next.next = new ListNode(1);
        b.next.next.next = common;
        System.out.println(getIntersectionNode(a, b).val); // 8
    }
}
