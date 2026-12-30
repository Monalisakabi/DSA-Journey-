public class MaximumAverageSubtree {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static class Result {
        int sum;
        int count;

        Result(int sum, int count) {
            this.sum = sum;
            this.count = count;
        }
    }

    static double maximumAverage;

    static Result dfs(TreeNode node) {

        if (node == null) {
            return new Result(0, 0);
        }

        Result left = dfs(node.left);
        Result right = dfs(node.right);

        int sum = node.val + left.sum + right.sum;
        int count = 1 + left.count + right.count;

        double average = (double) sum / count;

        maximumAverage = Math.max(
            maximumAverage, average
        );

        return new Result(sum, count);
    }

    public static double maximumAverageSubtree(TreeNode root) {

        maximumAverage = Double.NEGATIVE_INFINITY;

        dfs(root);

        return maximumAverage;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(6);
        root.right = new TreeNode(1);

        System.out.println(
            "Maximum Average Subtree: "
            + maximumAverageSubtree(root)
        );
    }
}