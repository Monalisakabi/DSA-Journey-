public class SearchInBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static boolean search(Node root, int key) {

        if (root == null) {
            return false;
        }

        if (root.data == key) {
            return true;
        }

        return search(root.left, key) ||
               search(root.right, key);
    }

    public static void main(String[] args) {

        Node root = new Node(10);

        root.left = new Node(20);
        root.right = new Node(30);

        root.left.left = new Node(40);
        root.left.right = new Node(50);

        int key = 50;

        if (search(root, key)) {
            System.out.println("Element " + key + " found in binary tree");
        } else {
            System.out.println("Element " + key + " not found in binary tree");
        }
    }
}