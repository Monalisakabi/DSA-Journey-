public class LongestZigZagPath {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int maxLength;

    public static int longestZigZag(TreeNode root) {
        maxLength = 0;
        dfs(root);
        return maxLength;
    }

    // leftLength: ZigZag path starting by going left
    // rightLength: ZigZag path starting by going right
    private static int[] dfs(TreeNode node) {

        if (node == null) {
            return new int[]{-1, -1};
        }

        int[] left = dfs(node.left);
        int[] right = dfs(node.right);

        int leftLength = left[1] + 1;
        int rightLength = right[0] + 1;

        maxLength = Math.max(maxLength,
                Math.max(leftLength, rightLength));

        return new int[]{leftLength, rightLength};
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(1);
        root.right.left = new TreeNode(1);
        root.right.left.right = new TreeNode(1);
        root.right.left.right.left = new TreeNode(1);

        System.out.println("Longest ZigZag Path: "
                + longestZigZag(root));
    }
}