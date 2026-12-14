class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
    }
}

public class FindFloorInBST {

    static int findFloor(Node root, int key) {

        int floor = -1;

        while (root != null) {

            if (root.data == key) {
                return root.data;
            }

            if (root.data < key) {
                floor = root.data;
                root = root.right;
            } else {
                root = root.left;
            }
        }

        return floor;
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);

        System.out.println("Floor of 45: " + findFloor(root, 45));
        System.out.println("Floor of 70: " + findFloor(root, 70));
        System.out.println("Floor of 10: " + findFloor(root, 10));
    }
}