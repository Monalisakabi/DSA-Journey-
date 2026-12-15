public class KthLargestElementInBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static int count = 0;
    static int answer = -1;

    static void findKthLargest(Node root, int k) {
        if (root == null || count >= k) {
            return;
        }

        // Visit right subtree first
        findKthLargest(root.right, k);

        count++;

        if (count == k) {
            answer = root.data;
            return;
        }

        // Visit left subtree
        findKthLargest(root.left, k);
    }

    public static void main(String[] args) {

        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);

        root.left.left = new Node(20);
        root.left.right = new Node(40);

        root.right.left = new Node(60);
        root.right.right = new Node(80);

        int k = 3;

        findKthLargest(root, k);

        System.out.println("Kth Largest Element: " + answer);
    }
}
