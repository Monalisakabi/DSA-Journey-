class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class FindCeilInBST {

    static int findCeil(Node root, int key) {

        int ceil = -1;

        while (root != null) {

            if (root.data == key) {
                return root.data;
            }

            if (root.data > key) {
                ceil = root.data;
                root = root.left;
            } else {
                root = root.right;
            }
        }

        return ceil;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        System.out.println("Ceil of 45: " + findCeil(root, 45));
        System.out.println("Ceil of 70: " + findCeil(root, 70));
        System.out.println("Ceil of 90: " + findCeil(root, 90));
    }
}