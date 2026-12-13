import java.util.*;

public class LeftViewOfBinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    static void leftView(Node root, int level, List<Integer> result) {

        if (root == null) {
            return;
        }

        // First node visited at each level
        if (level == result.size()) {
            result.add(root.data);
        }

        // Visit left subtree first
        leftView(root.left, level + 1, result);
        leftView(root.right, level + 1, result);
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        List<Integer> result = new ArrayList<>();

        leftView(root, 0, result);

        System.out.println("Left View: " + result);
    }
}