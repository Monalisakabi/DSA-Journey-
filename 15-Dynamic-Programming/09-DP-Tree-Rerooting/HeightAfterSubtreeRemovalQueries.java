import java.util.*;

public class HeightAfterSubtreeRemovalQueries {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    static int[] tin;
    static int[] tout;
    static int[] depth;
    static int[] prefix;
    static int[] suffix;

    static int timer;

    static void dfs(TreeNode node, int currentDepth) {

        if (node == null) {
            return;
        }

        tin[node.val] = timer;
        depth[timer] = currentDepth;
        timer++;

        dfs(node.left, currentDepth + 1);
        dfs(node.right, currentDepth + 1);

        tout[node.val] = timer - 1;
    }

    public static int[] treeQueries(
            TreeNode root, int[] queries) {

        int n = 100001;

        tin = new int[n];
        tout = new int[n];

        depth = new int[n];
        prefix = new int[n];
        suffix = new int[n];

        timer = 0;

        dfs(root, 0);

        prefix[0] = depth[0];

        for (int i = 1; i < timer; i++) {
            prefix[i] = Math.max(prefix[i - 1], depth[i]);
        }

        suffix[timer - 1] = depth[timer - 1];

        for (int i = timer - 2; i >= 0; i--) {
            suffix[i] = Math.max(suffix[i + 1], depth[i]);
        }

        int[] result = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {

            int node = queries[i];

            int left = tin[node];
            int right = tout[node];

            int leftMax = (left > 0)
                    ? prefix[left - 1] : -1;

            int rightMax = (right < timer - 1)
                    ? suffix[right + 1] : -1;

            result[i] = Math.max(leftMax, rightMax);
        }

        return result;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.right = new TreeNode(6);

        int[] queries = {2, 3, 4};

        int[] result = treeQueries(root, queries);

        System.out.println(
            "Height After Subtree Removal: "
            + Arrays.toString(result)
        );
    }
}