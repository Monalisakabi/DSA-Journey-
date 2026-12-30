public class LongestUnivaluePath {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int longestPath;

    static int dfs(TreeNode node) {

        if (node == null) {
            return 0;
        }

        int leftLength = dfs(node.left);
        int rightLength = dfs(node.right);

        int leftPath = 0;
        int rightPath = 0;

        if (node.left != null &&
            node.left.val == node.val) {

            leftPath = leftLength + 1;
        }

        if (node.right != null &&
            node.right.val == node.val) {

            rightPath = rightLength + 1;
        }

        longestPath = Math.max(
            longestPath,
            leftPath + rightPath
        );

        return Math.max(leftPath, rightPath);
    }

    public static int longestUnivaluePath(TreeNode root) {

        longestPath = 0;

        dfs(root);

        return longestPath;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(4);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(1);

        root.right.right = new TreeNode(5);

        System.out.println(
            "Longest Univalue Path: " +
            longestUnivaluePath(root)
        );
    }
}