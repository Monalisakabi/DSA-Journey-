public class LargestBSTInBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static class Info {
        int min;
        int max;
        int size;
        boolean isBST;

        Info(int min, int max, int size, boolean isBST) {
            this.min = min;
            this.max = max;
            this.size = size;
            this.isBST = isBST;
        }
    }

    static int largestBST = 0;

    static Info findLargestBST(Node root) {

        if (root == null) {
            return new Info(Integer.MAX_VALUE,
                            Integer.MIN_VALUE, 0, true);
        }

        Info left = findLargestBST(root.left);
        Info right = findLargestBST(root.right);

        if (left.isBST && right.isBST
                && root.data > left.max
                && root.data < right.min) {

            int size = left.size + right.size + 1;

            largestBST = Math.max(largestBST, size);

            return new Info(
                Math.min(root.data, left.min),
                Math.max(root.data, right.max),
                size,
                true
            );
        }

        return new Info(
            Integer.MIN_VALUE,
            Integer.MAX_VALUE,
            0,
            false
        );
    }

    public static void main(String[] args) {

        Node root = new Node(50);

        root.left = new Node(30);
        root.right = new Node(60);

        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.right = new Node(80);

        findLargestBST(root);

        System.out.println("Largest BST Size: " + largestBST);
    }
}
