class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class SearchInBST {

    static boolean search(Node root, int key) {

        if (root == null) {
            return false;
        }

        if (root.data == key) {
            return true;
        }

        if (key < root.data) {
            return search(root.left, key);
        }

        return search(root.right, key);
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        System.out.println("Search 40: " + search(root, 40));
        System.out.println("Search 90: " + search(root, 90));
    }
}