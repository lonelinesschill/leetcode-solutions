class Solution {
    public int rob(TreeNode root) {
        int[] result = calculate(root);

        return Math.max(result[0], result[1]);
    }

    private int[] calculate(TreeNode node) {
        if (node == null) {
            return new int[2];
        }

        int[] left = calculate(node.left);
        int[] right = calculate(node.right);

        int rob = node.val + left[1] + right[1];

        int skip = Math.max(left[0], left[1])
                 + Math.max(right[0], right[1]);

        return new int[]{rob, skip};
    }
}
