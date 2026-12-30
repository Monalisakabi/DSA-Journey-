public class SumOfRootToLeafBinaryNumbers {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int dfs(TreeNode node, int currentValue) {

        if (node == null) {
            return 0;
        }

        // Build the binary number from root to current node.
        currentValue = (currentValue << 1) | node.val;

        // If this is a leaf node, return its binary value.
        if (node.left == null && node.right == null) {
            return currentValue;
        }

        return dfs(node.left, currentValue)
                + dfs(node.right, currentValue);
    }

    public static int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(0);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(1);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(1);

        System.out.println(
            "Sum of Root-to-Leaf Binary Numbers: "
            + sumRootToLeaf(root)
        );
    }
}