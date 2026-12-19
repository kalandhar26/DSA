// Problem: Design Circular Queue (LeetCode 622)
// Link: https://leetcode.com/problems/design-circular-queue/
// Idea: Fixed array + head/tail pointers + size counter. Enqueue writes at
// (tail+1)%cap... standard ring buffer; empty when size==0, full when
// size==cap. O(1) all ops.

public class DesignCircularQueue {

    static class MyCircularQueue {
        private final int[] data;
        private int head = 0, tail = 0, size = 0;

        MyCircularQueue(int k) { data = new int[k]; }

        boolean enQueue(int value) {
            if (isFull()) return false;
            data[tail] = value;
            tail = (tail + 1) % data.length;
            size++;
            return true;
        }

        boolean deQueue() {
            if (isEmpty()) return false;
            head = (head + 1) % data.length;
            size--;
            return true;
        }

        int Front() { return isEmpty() ? -1 : data[head]; }
        int Rear() { return isEmpty() ? -1 : data[(tail - 1 + data.length) % data.length]; }
        boolean isEmpty() { return size == 0; }
        boolean isFull() { return size == data.length; }
    }

    public static void main(String[] args) {
        MyCircularQueue q = new MyCircularQueue(3);
        System.out.println(q.enQueue(1)); // true
        System.out.println(q.enQueue(2)); // true
        System.out.println(q.enQueue(3)); // true
        System.out.println(q.enQueue(4)); // false (full)
        System.out.println(q.Rear());     // 3
        System.out.println(q.deQueue());  // true
        System.out.println(q.enQueue(4)); // true
        System.out.println(q.Rear());     // 4
    }
}
