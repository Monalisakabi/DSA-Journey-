public class BSTToGreaterSumTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int sum = 0;

    static void convertToGreaterSumTree(Node root) {

        if (root == null) {
            return;
        }

        // Visit right subtree
        convertToGreaterSumTree(root.right);

        // Update current node
        sum += root.data;
        root.data = sum;

        // Visit left subtree
        convertToGreaterSumTree(root.left);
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

        Node root = new Node(4);

        root.left = new Node(1);
        root.right = new Node(6);

        root.left.left = new Node(0);
        root.left.right = new Node(2);
        root.left.right.right = new Node(3);

        root.right.left = new Node(5);
        root.right.right = new Node(7);
        root.right.right.right = new Node(8);

        sum = 0;

        convertToGreaterSumTree(root);

        System.out.print("Greater Sum Tree (Inorder): ");
        inorder(root);
    }
}
