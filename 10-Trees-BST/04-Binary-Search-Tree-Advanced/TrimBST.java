public class TrimBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node trimBST(Node root, int low, int high) {

        if (root == null) {
            return null;
        }

        if (root.data < low) {
            return trimBST(root.right, low, high);
        }

        if (root.data > high) {
            return trimBST(root.left, low, high);
        }

        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);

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

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        int low = 35;
        int high = 75;

        root = trimBST(root, low, high);

        System.out.print("Trimmed BST: ");
        inorder(root);
    }
}
