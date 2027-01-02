import java.util.LinkedList;
import java.util.Queue;

public class Codec {
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        preorder(root, sb);
        return sb.toString();
    }

    private void preorder(TreeNode node, StringBuilder sb) {
        if (node == null) return;
        sb.append(node.val).append(",");
        preorder(node.left, sb);
        preorder(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        if (data.isEmpty()) return null;
        Queue<Integer> queue = new LinkedList<>();
        for (String s : data.split(",")) {
            queue.offer(Integer.parseInt(s));
        }
        return buildBST(queue, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private TreeNode buildBST(Queue<Integer> queue, int min, int max) {
        if (queue.isEmpty()) return null;
        int val = queue.peek();
        if (val < min || val > max) return null;

        queue.poll();
        TreeNode root = new TreeNode(val);
        root.left = buildBST(queue, min, val);
        root.right = buildBST(queue, val, max);
        return root;
    }
}
