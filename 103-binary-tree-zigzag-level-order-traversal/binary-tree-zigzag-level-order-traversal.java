class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new java.util.ArrayList<>();
        if (root == null) return res;
        java.util.Deque<TreeNode> queue = new java.util.ArrayDeque<>();
        queue.offerLast(root);
        boolean leftToRight = true;
        while (!queue.isEmpty()) {
            int size = queue.size();
            java.util.LinkedList<Integer> level = new java.util.LinkedList<>();
            for (int i = 0; i < size; ++i) {
                TreeNode curr = queue.pollFirst();
                if (leftToRight) level.addLast(curr.val);
                else level.addFirst(curr.val);
                if (curr.left != null) queue.offerLast(curr.left);
                if (curr.right != null) queue.offerLast(curr.right);
            }
            res.add(level);
            leftToRight = !leftToRight;
        }
        return res;
    }
}