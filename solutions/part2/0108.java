
class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return makeTree(nums, 0, nums.length - 1);
    }

    public TreeNode makeTree(int[] nums, int left, int right) {

        if (left > right) {
            return null;
        }

        int middle = (left + right) / 2;

        TreeNode root = new TreeNode(nums[middle]);

        root.left = makeTree(nums, left, middle - 1);

        root.right = makeTree(nums, middle + 1, right);

        return root;
    }
}
