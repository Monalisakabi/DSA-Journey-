class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class ValidateBinarySearchTree {

    static boolean isValidBST(Node root, long min, long max) {

        if (root == null) {
            return true;
        }

        if (root.data <= min || root.data >= max) {
            return false;
        }

        return isValidBST(root.left, min, root.data) &&
               isValidBST(root.right, root.data, max);
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        System.out.println("Is Valid BST: " +
            isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE));

        // Create an invalid BST
        Node invalidRoot = new Node(50);
        invalidRoot.left = new Node(30);
        invalidRoot.right = new Node(70);
        invalidRoot.left.right = new Node(60);

        System.out.println("Is Valid BST: " +
            isValidBST(invalidRoot, Long.MIN_VALUE, Long.MAX_VALUE));
    }
}