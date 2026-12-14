class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class InorderPredecessorInBST {

    static Node findPredecessor(Node root, int key) {

        Node predecessor = null;

        while (root != null) {

            if (key > root.data) {
                predecessor = root;
                root = root.right;
            } else {
                root = root.left;
            }
        }

        return predecessor;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        Node result = findPredecessor(root, 60);

        if (result != null) {
            System.out.println("Inorder Predecessor of 60: " + result.data);
        } else {
            System.out.println("No Predecessor Found");
        }
    }
}