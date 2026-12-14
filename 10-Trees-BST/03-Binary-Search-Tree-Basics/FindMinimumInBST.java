class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class FindMinimumInBST {

    static int findMinimum(Node root) {

        if (root == null) {
            throw new IllegalArgumentException("BST is empty");
        }

        while (root.left != null) {
            root = root.left;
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

        System.out.println("Minimum Value: " + findMinimum(root));
    }
}