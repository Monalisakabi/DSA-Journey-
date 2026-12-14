class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class InorderSuccessorInBST {

    static Node findSuccessor(Node root, int key) {

        Node successor = null;

        while (root != null) {

            if (key < root.data) {
                successor = root;
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return successor;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        Node result = findSuccessor(root, 40);

        if (result != null) {
            System.out.println("Inorder Successor of 40: " + result.data);
        } else {
            System.out.println("No Successor Found");
        }
    }
}