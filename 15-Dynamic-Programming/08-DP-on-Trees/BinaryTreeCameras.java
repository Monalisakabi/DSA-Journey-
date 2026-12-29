public class BinaryTreeCameras {

    static int cameras;

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // States:
    // 0 = Node needs a camera
    // 1 = Node has a camera
    // 2 = Node is covered

    private static int dfs(TreeNode node) {

        if (node == null) {
            return 2;
        }

        int left = dfs(node.left);
        int right = dfs(node.right);

        if (left == 0 || right == 0) {
            cameras++;
            return 1;
        }

        if (left == 1 || right == 1) {
            return 2;
        }

        return 0;
    }

    public static int minCameraCover(TreeNode root) {

        cameras = 0;

        if (dfs(root) == 0) {
            cameras++;
        }

        return cameras;
    }

    public static void main(String[] args) {

        TreeNode root = new TreeNode(0);
        root.left = new TreeNode(0);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(0);

        System.out.println("Minimum Cameras Required: "
                + minCameraCover(root));
    }
}