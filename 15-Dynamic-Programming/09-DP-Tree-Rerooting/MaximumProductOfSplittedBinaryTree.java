public class MaximumProductOfSplittedBinaryTree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static final long MOD = 1_000_000_007L;

    static long totalSum;
    static long maximumProduct;

    // Calculate subtree sum and check possible splits.
    static long dfs(TreeNode node) {

        if (node == null) {
            return 0;
        }

        long leftSum = dfs(node.left);
        long rightSum = dfs(node.right);

        long subtreeSum = node.val + leftSum + rightSum;

        if (node != root) {
            long product = subtreeSum * (totalSum - subtreeSum);
            maximumProduct = Math.max(maximumProduct, product);
        }

        return subtreeSum;
    }

    static TreeNode root;

    public static int maxProduct(TreeNode treeRoot) {

        root = treeRoot;

        totalSum = 0;
        maximumProduct = 0;

        totalSum = calculateTotalSum(root);

        dfs(root);

        return (int) (maximumProduct % MOD);
    }

    static long calculateTotalSum(TreeNode node) {

        if (node == null) {
            return 0;
        }

        return node.val
                + calculateTotalSum(node.left)
                + calculateTotalSum(node.right);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);

        System.out.println(
            "Maximum Product: " + maxProduct(root)
        );
    }
}