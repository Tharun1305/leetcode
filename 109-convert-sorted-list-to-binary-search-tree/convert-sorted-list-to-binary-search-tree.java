class Solution {
    private ListNode curr;
    public TreeNode sortedListToBST(ListNode head) {
        int len = 0;
        ListNode temp = head;
        while (temp != null) {
            ++len;
            temp = temp.next;
        }
        curr = head;
        return build(0, len - 1);
    }
    private TreeNode build(int left, int right) {
        if (left > right) return null;
        int mid = left + ((right - left) >> 1);
        TreeNode leftNode = build(left, mid - 1);
        TreeNode root = new TreeNode(curr.val);
        root.left = leftNode;
        curr = curr.next;
        root.right = build(mid + 1, right);
        return root;
    }
}