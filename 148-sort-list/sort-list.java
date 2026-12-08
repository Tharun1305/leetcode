class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;
        int len = 0;
        ListNode curr = head;
        while (curr != null) {
            ++len;
            curr = curr.next;
        }
        ListNode dummy = new ListNode(0, head);
        for (int size = 1; size < len; size <<= 1) {
            ListNode prev = dummy;
            curr = dummy.next;
            while (curr != null) {
                ListNode left = curr;
                ListNode right = split(left, size);
                curr = split(right, size);
                prev = merge(prev, left, right);
            }
        }
        return dummy.next;
    }

    private ListNode split(ListNode head, int size) {
        if (head == null) return null;
        for (int i = 1; i < size && head.next != null; ++i) {
            head = head.next;
        }
        ListNode second = head.next;
        head.next = null;
        return second;
    }

    private ListNode merge(ListNode prev, ListNode l1, ListNode l2) {
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                prev.next = l1;
                l1 = l1.next;
            } else {
                prev.next = l2;
                l2 = l2.next;
            }
            prev = prev.next;
        }
        prev.next = l1 != null ? l1 : l2;
        while (prev.next != null) {
            prev = prev.next;
        }
        return prev;
    }
}