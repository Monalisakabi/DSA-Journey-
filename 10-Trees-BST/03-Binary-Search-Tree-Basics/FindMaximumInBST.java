class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class FindMaximumInBST {

    static int findMaximum(Node root) {

        if (root == null) {
            throw new IllegalArgumentException("BST is empty");
        }

        while (root.right != null) {
            root = root.right;
        }

        return root.data;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        System.out.println("Maximum Value: " + findMaximum(root));
    }
}