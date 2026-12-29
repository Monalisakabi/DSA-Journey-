public class MaximumSumBSTInBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int maxSum;

    // Information returned by each subtree
    static class Info {
        int min;
        int max;
        int sum;
        boolean isBST;

        Info(int min, int max, int sum, boolean isBST) {
            this.min = min;
            this.max = max;
            this.sum = sum;
            this.isBST = isBST;
        }
    }

    public static int maxSumBST(TreeNode root) {
        maxSum = 0;
        dfs(root);
        return maxSum;
    }

    private static Info dfs(TreeNode node) {

        if (node == null) {
            return new Info(
                Integer.MAX_VALUE,
                Integer.MIN_VALUE,
                0,
                true
            );
        }

        Info left = dfs(node.left);
        Info right = dfs(node.right);

        if (left.isBST && right.isBST
                && node.val > left.max
                && node.val < right.min) {

            int sum = node.val + left.sum + right.sum;

            maxSum = Math.max(maxSum, sum);

            return new Info(
                Math.min(node.val, left.min),
                Math.max(node.val, right.max),
                sum,
                true
            );
        }

        return new Info(0, 0, 0, false);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(4);

        root.left = new TreeNode(2);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(7);

        System.out.println("Maximum Sum BST: " + maxSumBST(root));
    }
}