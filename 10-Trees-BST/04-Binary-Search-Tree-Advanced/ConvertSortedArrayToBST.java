public class ConvertSortedArrayToBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static Node sortedArrayToBST(int[] arr, int left, int right) {

        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        Node root = new Node(arr[mid]);

        root.left = sortedArrayToBST(arr, left, mid - 1);
        root.right = sortedArrayToBST(arr, mid + 1, right);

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

        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        Node root = sortedArrayToBST(arr, 0, arr.length - 1);

        System.out.print("Inorder Traversal: ");
        inorder(root);
    }
}
