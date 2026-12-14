class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class DeleteNodeInBST {

    static Node findMinimum(Node root) {
        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    static Node deleteNode(Node root, int key) {

        if (root == null) {
            return null;
        }

        if (key < root.data) {
            root.left = deleteNode(root.left, key);
        } 
        else if (key > root.data) {
            root.right = deleteNode(root.right, key);
        } 
        else {

            // Case 1: No child
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2: One child
            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Case 3: Two children
            Node successor = findMinimum(root.right);
            root.data = successor.data;
            root.right = deleteNode(root.right, successor.data);
        }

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

        System.out.println("Before Deletion:");
        inorder(root);

        root = deleteNode(root, 50);

        System.out.println("\nAfter Deletion:");
        inorder(root);
    }
}