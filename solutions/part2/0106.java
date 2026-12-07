import java.util.HashMap;
import java.util.Map;

class Solution {
    private int postIndex;
    private Map<Integer, Integer> inorderIndexMap;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        // Start from the last element of postorder (the overall root)
        postIndex = postorder.length - 1;
        
        // Store inorder values and their indices for O(1) lookup
        inorderIndexMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndexMap.put(inorder[i], i);
        }

        return helper(postorder, 0, inorder.length - 1);
    }

    private TreeNode helper(int[] postorder, int left, int right) {
        // Base case: no elements to construct the subtree
        if (left > right) {
            return null;
        }

        // 1. Pick the current root from postorder and decrement the index
        int rootVal = postorder[postIndex--];
        TreeNode root = new TreeNode(rootVal);

        // 2. Find where this root splits the inorder array
        int mid = inorderIndexMap.get(rootVal);

        // 3. Build RIGHT subtree first, then LEFT subtree
        root.right = helper(postorder, mid + 1, right);
        root.left = helper(postorder, left, mid - 1);

        return root;
    }
}
