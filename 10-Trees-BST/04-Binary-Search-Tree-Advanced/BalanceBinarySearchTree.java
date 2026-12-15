import java.util.ArrayList;
import java.util.List;

public class BalanceBinarySearchTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void inorder(Node root, List<Integer> values) {
        if (root == null) {
            return;
        }

        inorder(root.left, values);
        values.add(root.data);
        inorder(root.right, values);
    }

    static Node buildBalancedBST(List<Integer> values, int left, int right) {
        if (left > right) {
            return null;
        }

        int mid = left + (right - left) / 2;

        Node root = new Node(values.get(mid));

        root.left = buildBalancedBST(values, left, mid - 1);
        root.right = buildBalancedBST(values, mid + 1, right);

        return root;
    }

    static Node balanceBST(Node root) {
        List<Integer> values = new ArrayList<>();

        inorder(root, values);

        return buildBalancedBST(values, 0, values.size() - 1);
    }

    static void preorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {

        // Creating an unbalanced BST
        Node root = new Node(10);
        root.right = new Node(20);
        root.right.right = new Node(30);
        root.right.right.right = new Node(40);
        root.right.right.right.right = new Node(50);

        System.out.print("Before Balancing: ");
        preorder(root);

        root = balanceBST(root);

        System.out.println();

        System.out.print("After Balancing: ");
        preorder(root);
    }
}
