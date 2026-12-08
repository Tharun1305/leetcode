class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            ++n;
        }
        k %= n;
        if (k == 0) return head;
        tail.next = head;
        int steps = n - k;
        for (int i = 0; i < steps; ++i) tail = tail.next;
        ListNode newHead = tail.next;
        tail.next = null;
        return newHead;
    }
}