class Solution {
    long maxSum = 0;

    long[] dfs(TreeNode root) {
        if (root == null) return new long[]{Long.MAX_VALUE, Long.MIN_VALUE, 0, 1};

        long[] l = dfs(root.left);
        long[] r = dfs(root.right);

        if (l[3] == 1 && r[3] == 1 && root.val > l[1] && root.val < r[0]) {
            long sum = l[2] + r[2] + root.val;
            maxSum = Math.max(maxSum, sum);
            return new long[]{Math.min(root.val, l[0]), Math.max(root.val, r[1]), sum, 1};
        }

        return new long[]{0, 0, 0, 0};
    }

    public int maxSumBST(TreeNode root) {
        dfs(root);
        return (int) maxSum;
    }
}