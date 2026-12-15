public class ConstructBSTFromPreorder {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int index = 0;

    static Node buildBST(int[] preorder, long min, long max) {

        if (index >= preorder.length) {
            return null;
        }

        int value = preorder[index];

        if (value <= min || value >= max) {
            return null;
        }

        Node root = new Node(value);
        index++;

        root.left = buildBST(preorder, min, value);
        root.right = buildBST(preorder, value, max);

        return root;
    }

    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        int[] preorder = {50, 30, 20, 40, 70, 60, 80};

        index = 0;

        Node root = buildBST(
            preorder,
            Long.MIN_VALUE,
            Long.MAX_VALUE
        );

        System.out.print("Inorder Traversal: ");
        inorder(root);
    }
}
