// Problem: Merge k Sorted Lists (LeetCode 23)
// Link: https://leetcode.com/problems/merge-k-sorted-lists/
// Idea: Min-heap of list heads ordered by node value — always extract the
// smallest head, append it, push its next. O(N log k).

import java.util.*;

public class MergeKSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int v) { val = v; }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));
        for (ListNode head : lists) {
            if (head != null) heap.offer(head);
        }
        ListNode dummy = new ListNode(0), tail = dummy;
        while (!heap.isEmpty()) {
            ListNode node = heap.poll();
            tail.next = node;
            tail = node;
            if (node.next != null) heap.offer(node.next);
        }
        return dummy.next;
    }

    static ListNode build(int[] vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        ListNode[] lists = {build(new int[]{1,4,5}), build(new int[]{1,3,4}), build(new int[]{2,6})};
        print(mergeKLists(lists)); // 1 1 2 3 4 4 5 6
    }
}
