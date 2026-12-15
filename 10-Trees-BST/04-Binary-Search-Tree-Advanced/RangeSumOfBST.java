public class RangeSumOfBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int rangeSum(Node root, int low, int high) {

        if (root == null) {
            return 0;
        }

        if (root.data < low) {
            return rangeSum(root.right, low, high);
        }

        if (root.data > high) {
            return rangeSum(root.left, low, high);
        }

        return root.data
                + rangeSum(root.left, low, high)
                + rangeSum(root.right, low, high);
    }

    public static void main(String[] args) {

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        int low = 35;
        int high = 75;

        int result = rangeSum(root, low, high);

        System.out.println("Range: " + low + " to " + high);
        System.out.println("Range Sum: " + result);
    }
}
