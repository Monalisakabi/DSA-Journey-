public class RecoverBinarySearchTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node first = null;
    static Node middle = null;
    static Node last = null;
    static Node previous = null;

    static void inorder(Node root) {
        if (root == null) {
            return;
        }

        inorder(root.left);

        if (previous != null && previous.data > root.data) {

            if (first == null) {
                first = previous;
                middle = root;
            } else {
                last = root;
            }
        }

        previous = root;

        inorder(root.right);
    }

    static void recoverTree(Node root) {

        inorder(root);

        if (first != null && last != null) {
            int temp = first.data;
            first.data = last.data;
            last.data = temp;
        } else if (first != null && middle != null) {
            int temp = first.data;
            first.data = middle.data;
            middle.data = temp;
        }
    }

    static void printInorder(Node root) {
        if (root == null) {
            return;
        }

        printInorder(root.left);
        System.out.print(root.data + " ");
        printInorder(root.right);
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(40);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(30);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        System.out.print("Before Recovery: ");
        printInorder(root);

        recoverTree(root);

        System.out.println();

        System.out.print("After Recovery: ");
        printInorder(root);
    }
}
