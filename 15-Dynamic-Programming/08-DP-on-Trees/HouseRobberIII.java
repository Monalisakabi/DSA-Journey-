public class HouseRobberIII {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static int rob(TreeNode root) {
        int[] result = solve(root);
        return Math.max(result[0], result[1]);
    }

    // result[0] = maximum sum when node is excluded
    // result[1] = maximum sum when node is included
    private static int[] solve(TreeNode node) {

        if (node == null) {
            return new int[]{0, 0};
        }

        int[] left = solve(node.left);
        int[] right = solve(node.right);

        int exclude = Math.max(left[0], left[1])
                    + Math.max(right[0], right[1]);

        int include = node.val + left[0] + right[0];

        return new int[]{exclude, include};
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(1);

        System.out.println("Maximum Robbery Amount: " + rob(root));
    }
}