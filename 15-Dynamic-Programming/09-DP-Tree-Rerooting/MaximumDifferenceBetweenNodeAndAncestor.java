public class MaximumDifferenceBetweenNodeAndAncestor {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int maximumDifference(TreeNode node,
                                 int minimum,
                                 int maximum) {

        if (node == null) {
            return maximum - minimum;
        }

        minimum = Math.min(minimum, node.val);
        maximum = Math.max(maximum, node.val);

        int leftDifference = maximumDifference(
            node.left, minimum, maximum
        );

        int rightDifference = maximumDifference(
            node.right, minimum, maximum
        );

        return Math.max(leftDifference, rightDifference);
    }

    public static int maxAncestorDiff(TreeNode root) {

        if (root == null) {
            return 0;
        }

        return maximumDifference(
            root, root.val, root.val
        );
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(8);

        root.left = new TreeNode(3);
        root.right = new TreeNode(10);

        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(6);

        root.left.right.left = new TreeNode(4);
        root.left.right.right = new TreeNode(7);

        root.right.right = new TreeNode(14);
        root.right.right.left = new TreeNode(13);

        System.out.println(
            "Maximum Ancestor Difference: "
            + maxAncestorDiff(root)
        );
    }
}